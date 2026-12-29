package com.credhealth.crm.service;

import com.credhealth.crm.dto.BillingResponse;
import com.credhealth.crm.dto.InvoiceRequest;
import com.credhealth.crm.entity.Invoice;
import com.credhealth.crm.entity.Tenant;
import com.credhealth.crm.repository.InvoiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

// Builds the reply for the Billing & Invoices screen, saves new invoices and changes their status
@Service
public class BillingService {

    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    // GST is 18% of the base price
    private static final BigDecimal GST_RATE = new BigDecimal("0.18");

    private final InvoiceRepository invoiceRepository;
    private final TenantService tenantService;

    public BillingService(InvoiceRepository invoiceRepository, TenantService tenantService) {
        this.invoiceRepository = invoiceRepository;
        this.tenantService = tenantService;
    }

    public BillingResponse getBilling() {
        List<Invoice> invoices = invoiceRepository.findAllByOrderByIdDesc();
        // asOfDate is today, e.g. "29 Dec 2026"
        return new BillingResponse(LocalDate.now().format(DAY_FORMAT), invoices);
    }

    // Generate Invoice: saves a new invoice for a tenant and returns it
    @Transactional
    public Invoice create(InvoiceRequest request) {
        Tenant tenant = tenantService.findTenant(request.tenantId());

        // Next free id: INV-1001, INV-1002, ...
        long number = 1000 + invoiceRepository.count() + 1;
        while (invoiceRepository.existsById("INV-" + number)) {
            number++;
        }

        // Invoice number, e.g. CRD-2026-27-01 (financial year, then the invoice's number)
        LocalDate today = LocalDate.now();
        String invoiceNumber = String.format("CRD-%s-%02d", financialYear(today), number - 1000);

        // Prices: base price of the plan, 18% GST, and the total
        BigDecimal baseAmount = basePrice(request.plan(), request.cycle());
        BigDecimal gstAmount = baseAmount.multiply(GST_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalAmount = baseAmount.add(gstAmount);

        String status = request.status() == null || request.status().isBlank() ? "Unpaid" : request.status();

        Invoice invoice = new Invoice(
                "INV-" + number,
                invoiceNumber,
                request.tenantId(),
                tenant.getName(),
                TenantService.referenceId(tenant),   // e.g. #0000004
                maskGstin(tenant.getGstin()),        // e.g. 29••••••••••1Z5
                request.plan(),
                request.cycle(),
                baseAmount,
                gstAmount,
                totalAmount,
                today,
                status);

        return invoiceRepository.save(invoice);
    }

    // Mark as Paid (or any other status): changes one invoice's status and returns it
    @Transactional
    public Invoice updateStatus(String id, String status) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found."));
        invoice.setStatus(status);
        return invoiceRepository.save(invoice);
    }

    // The same prices as the frontend's Generate Invoice form
    private BigDecimal basePrice(String plan, String cycle) {
        boolean isYearly = cycle.equals("Yearly");
        if (plan.equals("Basic")) {
            return new BigDecimal(isYearly ? "4990.00" : "499.00");
        }
        if (plan.equals("Premium")) {
            return new BigDecimal(isYearly ? "9990.00" : "999.00");
        }
        return new BigDecimal(isYearly ? "14990.00" : "1499.00");   // Professional
    }

    // Indian financial year (April to March): Dec 2026 gives "2026-27", Feb 2027 gives "2026-27"
    private String financialYear(LocalDate date) {
        int startYear = date.getMonthValue() >= 4 ? date.getYear() : date.getYear() - 1;
        return startYear + "-" + String.format("%02d", (startYear + 1) % 100);
    }

    // Shows only the first 2 and last 3 characters of the GSTIN, like the frontend's sample data
    private String maskGstin(String gstin) {
        if (gstin == null || gstin.length() < 5) {
            return "Not provided";
        }
        return gstin.substring(0, 2) + "••••••••••" + gstin.substring(gstin.length() - 3);
    }
}

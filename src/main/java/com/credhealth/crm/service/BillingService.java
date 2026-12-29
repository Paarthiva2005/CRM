package com.credhealth.crm.service;

import com.credhealth.crm.dto.BillingResponse;
import com.credhealth.crm.entity.Invoice;
import com.credhealth.crm.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Billing & Invoices screen
@Service
public class BillingService {

    // The day the sample data was written for, shown by the frontend
    private static final String AS_OF_DATE = "25 Dec 2026";

    private final InvoiceRepository invoiceRepository;

    public BillingService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public BillingResponse getBilling() {
        List<Invoice> invoices = invoiceRepository.findAllByOrderByIdDesc();
        return new BillingResponse(AS_OF_DATE, invoices);
    }
}

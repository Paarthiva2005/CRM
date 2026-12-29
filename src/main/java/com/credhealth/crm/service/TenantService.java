package com.credhealth.crm.service;

import com.credhealth.crm.dto.TenantDetails;
import com.credhealth.crm.dto.TenantOffer;
import com.credhealth.crm.dto.TenantRequest;
import com.credhealth.crm.dto.TenantResponse;
import com.credhealth.crm.entity.Subscription;
import com.credhealth.crm.entity.Tenant;
import com.credhealth.crm.repository.SubscriptionRepository;
import com.credhealth.crm.repository.TenantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Builds the reply for the Tenants screen, and saves new tenants
@Service
public class TenantService {

    private final TenantRepository tenantRepository;
    private final SubscriptionRepository subscriptionRepository;

    public TenantService(TenantRepository tenantRepository, SubscriptionRepository subscriptionRepository) {
        this.tenantRepository = tenantRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    public List<TenantResponse> getAll() {
        List<TenantResponse> replies = new ArrayList<>();
        for (Tenant tenant : tenantRepository.findAllByOrderByIdDesc()) {
            replies.add(TenantResponse.from(tenant));
        }
        return replies;
    }

    // Finds a tenant by the id the frontend uses, e.g. "TEN-4".
    // Used by Schedule Demo and Generate Invoice. Unknown id: 404 "Tenant not found."
    public Tenant findTenant(String tenantId) {
        try {
            Long id = Long.valueOf(tenantId.replace(TenantResponse.ID_PREFIX, ""));
            return tenantRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant not found."));
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant not found.");
        }
    }

    // The reference shown under a business name, e.g. #0000004 for TEN-4
    public static String referenceId(Tenant tenant) {
        return String.format("#%07d", tenant.getId());
    }

    // Saves a tenant from the Add Tenant form, plus a subscription for its plan,
    // and returns the tenant in the same shape as the list.
    // @Transactional: both are saved together, or neither is saved if something fails.
    @Transactional
    public TenantResponse create(TenantRequest request) {
        TenantOffer offer = request.offer();
        TenantDetails details = request.details();

        Tenant tenant = new Tenant();

        // Fields from the form
        tenant.setName(request.name().trim());
        tenant.setOwner(request.owner().trim());
        tenant.setWallet(request.wallet());
        tenant.setStatus(request.status());

        tenant.setOfferPlan(offer.plan());
        tenant.setOfferCycle(offer.cycle());
        tenant.setOfferBase(offer.base());
        tenant.setOfferTax(offer.tax());

        tenant.setContact(details.contact().trim());
        tenant.setMobile(details.mobile());
        tenant.setDialCode(details.dialCode());
        tenant.setEmail(details.email().trim());
        tenant.setGstin(details.gstin().toUpperCase());
        tenant.setCity(details.city().trim());
        tenant.setRegion(details.region());
        tenant.setAddress(details.address().trim());
        tenant.setApiAccess(details.apiAccess());

        // Fields the backend fills in, the same way the frontend did in mock mode
        String mobile = details.mobile();
        tenant.setDigits(mobile.substring(mobile.length() - 4)); // last 4 digits of the mobile
        tenant.setUsed(0);
        tenant.setSeats(1);
        tenant.setRemark("New tenant");

        if (offer.plan().equals("Free Trial")) {
            tenant.setDays(7);
        } else {
            tenant.setDays(0);
        }

        // The database gives the new id (1, 2, 3...), shown as TEN-1, TEN-2, TEN-3...
        Tenant saved = tenantRepository.save(tenant);

        // The plan chosen on the form becomes the tenant's first subscription
        subscriptionRepository.save(createSubscription(saved));

        return TenantResponse.from(saved);
    }

    // Builds the first subscription for a new tenant, so it shows on the Subscriptions page
    private Subscription createSubscription(Tenant tenant) {
        String plan = tenant.getOfferPlan();
        boolean isTrial = plan.equals("Free Trial");
        boolean isYearly = tenant.getOfferCycle().equals("Yearly");
        boolean isActive = tenant.getStatus().equals("Active");

        // Next free id: SUB-1001, SUB-1002, ...
        long number = 1000 + subscriptionRepository.count() + 1;
        while (subscriptionRepository.existsById("SUB-" + number)) {
            number++;
        }

        // Dates, the same lengths as the frontend's sample data
        LocalDate startDate = LocalDate.now();
        LocalDate endDate;
        String cycle;
        if (isTrial) {
            cycle = "7-day trial";
            endDate = startDate.plusDays(6);
        } else if (isYearly) {
            cycle = "Yearly";
            endDate = startDate.plusYears(1).minusDays(1);
        } else {
            cycle = "Monthly";
            endDate = startDate.plusDays(29);
        }

        // Price including GST = base price + tax
        BigDecimal inclGst = tenant.getOfferBase().add(tenant.getOfferTax());

        String status;
        String kind;
        String gateway;
        BigDecimal paid;
        if (isTrial) {
            status = "Trial active";
            kind = "Trial";
            gateway = "No charge";
            paid = BigDecimal.ZERO;
        } else if (isActive) {
            status = "Active";
            kind = "New";
            gateway = "Razorpay";
            paid = inclGst;
        } else {
            // Tenant is Inactive or on hold: the subscription waits for payment
            status = "Pending";
            kind = "New";
            gateway = "Razorpay";
            paid = BigDecimal.ZERO;
        }

        return new Subscription(
                "SUB-" + number,
                TenantResponse.ID_PREFIX + tenant.getId(),       // e.g. TEN-1
                tenant.getName(),
                referenceId(tenant),                             // e.g. #0000001
                plan,
                cycle,
                inclGst,
                BigDecimal.ZERO,                                // no credit
                paid,
                gateway,
                planId(plan, isYearly),
                startDate,
                endDate,
                tenant.getOwner(),
                status,
                kind);
    }

    // The plan ids used on the Plans & Pricing page
    private String planId(String plan, boolean isYearly) {
        if (plan.equals("Free Trial")) {
            return "PLN-001";
        }
        if (plan.equals("Basic")) {
            return isYearly ? "PLN-003" : "PLN-002";
        }
        if (plan.equals("Premium")) {
            return isYearly ? "PLN-005" : "PLN-004";
        }
        if (plan.equals("Professional")) {
            return isYearly ? "PLN-007" : "PLN-006";
        }
        return "";
    }
}

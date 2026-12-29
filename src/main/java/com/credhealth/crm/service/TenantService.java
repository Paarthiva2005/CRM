package com.credhealth.crm.service;

import com.credhealth.crm.dto.TenantDetails;
import com.credhealth.crm.dto.TenantOffer;
import com.credhealth.crm.dto.TenantRequest;
import com.credhealth.crm.dto.TenantResponse;
import com.credhealth.crm.entity.Tenant;
import com.credhealth.crm.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Builds the reply for the Tenants screen, and saves new tenants
@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public List<TenantResponse> getAll() {
        List<TenantResponse> replies = new ArrayList<>();
        for (Tenant tenant : tenantRepository.findAllByOrderByIdDesc()) {
            replies.add(TenantResponse.from(tenant));
        }
        return replies;
    }

    // Saves a tenant from the Add Tenant form and returns it in the same shape as the list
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
        return TenantResponse.from(saved);
    }
}

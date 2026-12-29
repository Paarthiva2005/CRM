package com.credhealth.crm.dto;

import com.credhealth.crm.entity.Tenant;

import java.math.BigDecimal;

// A tenant in exactly the frontend's Account shape
public record TenantResponse(
        String id,
        String name,
        String digits,
        String status,
        String remark,
        String owner,
        Integer used,
        Integer seats,
        BigDecimal wallet,
        Integer days,
        TenantOffer offer,
        TenantDetails details
) {
    public static final String ID_PREFIX = "TEN-";

    public static TenantResponse from(Tenant t) {
        TenantOffer offer = new TenantOffer(t.getOfferPlan(), t.getOfferCycle(), t.getOfferBase(), t.getOfferTax());

        // Contact is required whenever details were saved, so it tells us if there are details
        TenantDetails details = t.getContact() == null ? null : new TenantDetails(
                t.getContact(), t.getMobile(), t.getDialCode(), t.getEmail(), t.getGstin(),
                t.getCity(), t.getRegion(), t.getAddress(), t.getApiAccess());

        return new TenantResponse(
                ID_PREFIX + t.getId(), t.getName(), t.getDigits(), t.getStatus(), t.getRemark(), t.getOwner(),
                t.getUsed(), t.getSeats(), t.getWallet(), t.getDays(), offer, details);
    }
}

package com.credhealth.crm.dto;

import java.util.List;

// The reply for GET /api/renewals, in the frontend's RenewalsPayload shape: { asOfDate, windowLabel, items }
public record RenewalsResponse(
        String asOfDate,
        String windowLabel,
        List<RenewalItem> items
) {
}

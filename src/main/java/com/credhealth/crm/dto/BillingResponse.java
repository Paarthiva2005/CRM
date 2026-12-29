package com.credhealth.crm.dto;

import com.credhealth.crm.entity.Invoice;

import java.util.List;

// The reply for GET /api/billing/invoices, in the frontend's BillingPayload shape: { asOfDate, invoices }
public record BillingResponse(
        String asOfDate,
        List<Invoice> invoices
) {
}

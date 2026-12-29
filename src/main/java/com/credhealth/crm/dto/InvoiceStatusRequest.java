package com.credhealth.crm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// The body for PATCH /api/billing/invoices/{id}/status, sent by "Mark as Paid": { "status": "Paid" }
public record InvoiceStatusRequest(
        @NotBlank(message = "Status is required.")
        @Pattern(regexp = "Paid|Unpaid|Overdue", message = "Status must be Paid, Unpaid or Overdue.")
        String status
) {
}

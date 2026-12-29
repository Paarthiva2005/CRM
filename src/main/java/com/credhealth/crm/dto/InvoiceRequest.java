package com.credhealth.crm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// The body for POST /api/billing/invoices, sent by the Generate Invoice form.
// The backend fills in the rest: invoice number, prices, GST, date and the tenant's details.
public record InvoiceRequest(
        @NotBlank(message = "Choose a tenant.")
        String tenantId,            // e.g. TEN-4

        @NotBlank(message = "Choose a plan.")
        @Pattern(regexp = "Basic|Premium|Professional", message = "Plan must be Basic, Premium or Professional.")
        String plan,

        @NotBlank(message = "Choose a billing cycle.")
        @Pattern(regexp = "Monthly|Yearly", message = "Billing cycle must be Monthly or Yearly.")
        String cycle,

        // Optional: Unpaid when empty
        @Pattern(regexp = "Paid|Unpaid|Overdue", message = "Status must be Paid, Unpaid or Overdue.")
        String status
) {
}

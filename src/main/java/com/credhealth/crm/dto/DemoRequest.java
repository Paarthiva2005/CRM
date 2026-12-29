package com.credhealth.crm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

// The body for POST /api/demos, sent by the Schedule Demo form.
// The backend fills in the rest: id, business name, reference id, status and intent.
public record DemoRequest(
        @NotBlank(message = "Choose a tenant.")
        String tenantId,            // e.g. TEN-4

        @NotNull(message = "Choose a demo date.")
        LocalDate date,             // e.g. 2026-12-30

        @NotBlank(message = "Choose a demo time.")
        String time,                // e.g. 03:00 PM

        String contactName,         // optional: the tenant's contact is used when empty
        String phone,               // optional: the tenant's mobile is used when empty

        @NotBlank(message = "Choose who will give the demo.")
        String assignedTo,          // e.g. Mira Shah

        String remarks              // optional
) {
}

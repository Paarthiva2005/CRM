package com.credhealth.crm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

// The tenant's plan and price, e.g. { "plan": "Basic", "cycle": "Monthly", "base": 499, "tax": 89.82 }
// Used in replies, and in the Add Tenant request (the checks below only run for the request)
public record TenantOffer(
        @NotBlank(message = "Plan is required")
        String plan,

        @NotBlank(message = "Plan cycle is required")
        String cycle,

        @NotNull(message = "Plan price is required")
        @PositiveOrZero(message = "Plan price must be 0 or more")
        BigDecimal base,

        @NotNull(message = "Plan tax is required")
        @PositiveOrZero(message = "Plan tax must be 0 or more")
        BigDecimal tax
) {
}

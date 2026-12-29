package com.credhealth.crm.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

// What the frontend's Add Tenant form sends to POST /api/tenants.
// The backend fills in the rest itself: id, digits, used, seats, remark and days.
public record TenantRequest(
        @NotBlank(message = "Business name is required")
        String name,

        @NotBlank(message = "Owner is required")
        String owner,

        @NotNull(message = "Wallet is required")
        @PositiveOrZero(message = "Wallet must be 0 or more")
        @Digits(integer = 12, fraction = 2, message = "Wallet can have up to two decimals")
        BigDecimal wallet,

        @NotBlank(message = "Status is required")
        @Pattern(regexp = "Active|Inactive|Pending Approval / On Hold",
                message = "Status must be Active, Inactive or Pending Approval / On Hold")
        String status,

        // @Valid also runs the checks inside TenantOffer and TenantDetails
        @NotNull(message = "Plan is required")
        @Valid
        TenantOffer offer,

        @NotNull(message = "Contact details are required")
        @Valid
        TenantDetails details
) {
}

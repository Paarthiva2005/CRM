package com.credhealth.crm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

// The tenant's contact details, the same fields as the frontend's Account "details"
// Used in replies, and in the Add Tenant request (the checks below only run for the request)
public record TenantDetails(
        @NotBlank(message = "Contact name is required")
        String contact,

        @NotNull(message = "Mobile number is required")
        @Pattern(regexp = "\\d{10}", message = "Enter a 10-digit mobile number.")
        String mobile,

        @NotBlank(message = "Dial code is required")
        String dialCode,

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email address.")
        String email,

        @NotNull(message = "GSTIN is required")
        @Pattern(regexp = "[A-Za-z0-9]{15}", message = "Enter a 15-character GSTIN.")
        String gstin,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "Region is required")
        String region,

        @NotBlank(message = "Address is required")
        String address,

        @NotNull(message = "API access is required")
        Boolean apiAccess
) {
}

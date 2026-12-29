package com.credhealth.crm.dto;

// Goes inside ApiResponse.data after a successful login
public record LoginData(
        boolean authenticated,
        String token,
        String email,
        String name
) {
}

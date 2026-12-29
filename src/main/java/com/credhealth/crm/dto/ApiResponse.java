package com.credhealth.crm.dto;

import org.springframework.http.HttpStatusCode;

// The reply shape the CredCRM frontend expects: { success, statusCode, message, data }
public record ApiResponse<T>(
        boolean success,
        int statusCode,
        String message,
        T data
) {
    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, 200, message, data);
    }

    public static ApiResponse<Void> error(HttpStatusCode status, String message) {
        return new ApiResponse<>(false, status.value(), message, null);
    }
}

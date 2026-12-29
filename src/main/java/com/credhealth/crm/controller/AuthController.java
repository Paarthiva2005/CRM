package com.credhealth.crm.controller;

import com.credhealth.crm.dto.ApiResponse;
import com.credhealth.crm.dto.LoginData;
import com.credhealth.crm.dto.LoginRequest;
import com.credhealth.crm.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginData> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok("Signed in successfully.", authService.login(request));
    }
}

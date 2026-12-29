package com.credhealth.crm.controller;

import com.credhealth.crm.dto.TenantRequest;
import com.credhealth.crm.dto.TenantResponse;
import com.credhealth.crm.service.TenantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// The URLs for the Tenants screen (both need the Super Admin token):
// GET /api/tenants to list tenants, POST /api/tenants to add one
@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @GetMapping
    public List<TenantResponse> getAll() {
        return tenantService.getAll();
    }

    // @Valid checks the form fields first; a bad field replies 400 with its message
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TenantResponse create(@Valid @RequestBody TenantRequest request) {
        return tenantService.create(request);
    }
}

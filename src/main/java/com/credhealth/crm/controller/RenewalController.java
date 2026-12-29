package com.credhealth.crm.controller;

import com.credhealth.crm.dto.RenewalsResponse;
import com.credhealth.crm.service.RenewalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Renewals screen: GET /api/renewals (needs the Super Admin token)
@RestController
@RequestMapping("/api/renewals")
public class RenewalController {

    private final RenewalService renewalService;

    public RenewalController(RenewalService renewalService) {
        this.renewalService = renewalService;
    }

    @GetMapping
    public RenewalsResponse getRenewals() {
        return renewalService.getRenewals();
    }
}

package com.credhealth.crm.controller;

import com.credhealth.crm.dto.BillingResponse;
import com.credhealth.crm.service.BillingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Billing & Invoices screen: GET /api/billing/invoices (needs the Super Admin token)
@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping("/invoices")
    public BillingResponse getBilling() {
        return billingService.getBilling();
    }
}

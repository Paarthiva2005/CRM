package com.credhealth.crm.controller;

import com.credhealth.crm.dto.BillingResponse;
import com.credhealth.crm.dto.InvoiceRequest;
import com.credhealth.crm.dto.InvoiceStatusRequest;
import com.credhealth.crm.entity.Invoice;
import com.credhealth.crm.service.BillingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// The URLs for the Billing & Invoices screen (they need the Super Admin token):
// GET   /api/billing/invoices              lists the invoices
// POST  /api/billing/invoices              Generate Invoice
// PATCH /api/billing/invoices/{id}/status  Mark as Paid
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

    // Generate Invoice: saves the invoice and returns it with 201 Created
    @PostMapping("/invoices")
    @ResponseStatus(HttpStatus.CREATED)
    public Invoice create(@Valid @RequestBody InvoiceRequest request) {
        return billingService.create(request);
    }

    // Mark as Paid: body { "status": "Paid" }, returns the changed invoice
    @PatchMapping("/invoices/{id}/status")
    public Invoice updateStatus(@PathVariable String id, @Valid @RequestBody InvoiceStatusRequest request) {
        return billingService.updateStatus(id, request.status());
    }
}

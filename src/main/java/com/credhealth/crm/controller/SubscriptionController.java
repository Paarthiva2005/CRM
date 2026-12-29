package com.credhealth.crm.controller;

import com.credhealth.crm.dto.SubscriptionsResponse;
import com.credhealth.crm.service.SubscriptionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Subscriptions screen: GET /api/subscriptions (needs the Super Admin token)
@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping
    public SubscriptionsResponse getSubscriptions() {
        return subscriptionService.getSubscriptions();
    }
}

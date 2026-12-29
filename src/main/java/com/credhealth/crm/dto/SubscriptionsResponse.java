package com.credhealth.crm.dto;

import com.credhealth.crm.entity.Subscription;
import com.credhealth.crm.entity.WalletTransaction;

import java.util.List;

// The reply for GET /api/subscriptions, in the frontend's SubscriptionsPayload shape:
// { asOfDate, subscriptions, walletTransactions }
public record SubscriptionsResponse(
        String asOfDate,
        List<Subscription> subscriptions,
        List<WalletTransaction> walletTransactions
) {
}

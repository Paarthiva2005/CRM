package com.credhealth.crm.service;

import com.credhealth.crm.dto.SubscriptionsResponse;
import com.credhealth.crm.entity.Subscription;
import com.credhealth.crm.entity.WalletTransaction;
import com.credhealth.crm.repository.SubscriptionRepository;
import com.credhealth.crm.repository.WalletTransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Subscriptions screen: subscriptions plus wallet transactions
@Service
public class SubscriptionService {

    // The day the sample data was written for, shown by the frontend
    private static final String AS_OF_DATE = "25 Dec 2026";

    private final SubscriptionRepository subscriptionRepository;
    private final WalletTransactionRepository walletTransactionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               WalletTransactionRepository walletTransactionRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.walletTransactionRepository = walletTransactionRepository;
    }

    public SubscriptionsResponse getSubscriptions() {
        List<Subscription> subscriptions = subscriptionRepository.findAllByOrderByIdAsc();
        List<WalletTransaction> walletTransactions = walletTransactionRepository.findAllByOrderByIdDesc();
        return new SubscriptionsResponse(AS_OF_DATE, subscriptions, walletTransactions);
    }
}

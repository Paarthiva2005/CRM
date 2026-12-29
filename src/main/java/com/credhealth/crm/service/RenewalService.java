package com.credhealth.crm.service;

import com.credhealth.crm.dto.RenewalItem;
import com.credhealth.crm.dto.RenewalsResponse;
import com.credhealth.crm.entity.Subscription;
import com.credhealth.crm.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Builds the reply for the Renewals screen.
// Renewals aren't stored: every time the page loads, the backend picks the subscriptions
// that end within the next 10 days (counted from the date each plan was bought).
@Service
public class RenewalService {

    // A subscription shows on the Renewals page when it has 10 days or fewer left
    private static final int RENEWAL_WINDOW_DAYS = 10;

    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    private final SubscriptionRepository subscriptionRepository;

    public RenewalService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public RenewalsResponse getRenewals() {
        LocalDate today = LocalDate.now();
        LocalDate lastDay = today.plusDays(RENEWAL_WINDOW_DAYS);

        List<RenewalItem> items = new ArrayList<>();
        for (Subscription subscription : subscriptionRepository.findByEndDateBetweenOrderByEndDateAscIdAsc(today, lastDay)) {
            // Only running plans need renewing (not Pending or Expired ones)
            String status = subscription.getStatus();
            if (status.equals("Active") || status.equals("Trial active")) {
                items.add(toRenewalItem(subscription, today));
            }
        }

        String asOfDate = today.format(DAY_FORMAT);                                 // e.g. 29 Dec 2026
        String windowLabel = asOfDate + " – " + lastDay.format(DAY_FORMAT);         // e.g. 29 Dec 2026 – 08 Jan 2027
        return new RenewalsResponse(asOfDate, windowLabel, items);
    }

    // Turns a subscription into a row for the Renewals page
    private RenewalItem toRenewalItem(Subscription subscription, LocalDate today) {
        // The Renewals page calls the trial cycle "7 days" (the Subscriptions page says "7-day trial")
        String cycle = subscription.getCycle();
        if (cycle.equals("7-day trial")) {
            cycle = "7 days";
        }

        long daysLeft = ChronoUnit.DAYS.between(today, subscription.getEndDate());

        return new RenewalItem(
                subscription.getId().replace("SUB-", "REN-"),   // SUB-1001 -> REN-1001
                subscription.getTenantId(),
                subscription.getBusinessName(),
                subscription.getReferenceId(),
                subscription.getPlan(),
                cycle,
                subscription.getEndDate(),
                daysLeft,
                subscription.getInclGst(),
                "Not notified",                                 // no reminder has been sent yet
                null,
                null);
    }
}

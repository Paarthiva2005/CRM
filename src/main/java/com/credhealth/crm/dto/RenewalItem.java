package com.credhealth.crm.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDate;

// One row on the Renewals page, in the frontend's RenewalItem shape.
// It isn't stored: the backend builds it from a subscription that ends within 10 days.
// Empty optional fields (last reminder) are left out of the JSON.
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RenewalItem(
        String id,                  // e.g. REN-1001 for subscription SUB-1001
        String tenantId,            // e.g. TEN-1
        String businessName,
        String referenceId,
        String plan,                // Basic, Premium, Professional or Free Trial
        String cycle,               // Monthly, Yearly or 7 days
        LocalDate expiryDate,       // the subscription's end date
        long daysLeft,              // days from today until expiry (0 = today)
        BigDecimal inclGst,         // price including GST
        String reminderStatus,      // Notified, Not notified or Scheduled
        String lastReminderChannel, // optional: WhatsApp, Email, SMS or Scheduled
        String lastReminderTime     // optional: e.g. "2 hours ago"
) {
}

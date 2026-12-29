package com.credhealth.crm.dto;

// One point on the Dashboard's "Tenant Growth & Onboarding" chart, e.g. { "month": "Dec", "count": 250 }
public record MonthCount(
        String month,
        long count
) {
}

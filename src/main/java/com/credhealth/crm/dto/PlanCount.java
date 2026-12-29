package com.credhealth.crm.dto;

// One slice of the Dashboard's "Tenants by Plan" chart, e.g. { "name": "Basic", "count": 100, "color": "#265ed6" }
public record PlanCount(
        String name,
        long count,
        String color
) {
}

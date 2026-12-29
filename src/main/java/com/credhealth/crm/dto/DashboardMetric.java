package com.credhealth.crm.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

// One number card at the top of the Dashboard, e.g. { "title": "Total Tenants", "value": 250, "icon": "users", "note": "..." }
// "icon" is left out of the JSON when it is empty (the Demos card has no icon on the frontend)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DashboardMetric(
        String title,
        long value,
        String icon,
        String note
) {
}

package com.credhealth.crm.dto;

import java.util.List;

// The reply for GET /api/dashboard, named like the frontend's dashboard data:
// { reportDate, metrics, growth, plans }
public record DashboardResponse(
        String reportDate,
        List<DashboardMetric> metrics,
        List<MonthCount> growth,
        List<PlanCount> plans
) {
}

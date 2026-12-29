package com.credhealth.crm.dto;

import com.credhealth.crm.entity.ActivityLog;

import java.util.List;

// The reply for GET /api/activity-logs, in the frontend's ActivityLogsPayload shape: { asOfDate, logs }
public record ActivityLogsResponse(
        String asOfDate,
        List<ActivityLog> logs
) {
}

package com.credhealth.crm.controller;

import com.credhealth.crm.dto.ActivityLogsResponse;
import com.credhealth.crm.service.ActivityLogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Audit Logs screen: GET /api/activity-logs (needs the Super Admin token)
@RestController
@RequestMapping("/api/activity-logs")
public class ActivityLogController {

    private final ActivityLogService activityLogService;

    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }

    @GetMapping
    public ActivityLogsResponse getActivityLogs() {
        return activityLogService.getActivityLogs();
    }
}

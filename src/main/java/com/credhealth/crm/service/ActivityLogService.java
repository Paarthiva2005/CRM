package com.credhealth.crm.service;

import com.credhealth.crm.dto.ActivityLogsResponse;
import com.credhealth.crm.entity.ActivityLog;
import com.credhealth.crm.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Audit Logs screen
@Service
public class ActivityLogService {

    // The day the sample data was written for, shown by the frontend
    private static final String AS_OF_DATE = "25 Dec 2026";

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogService(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    public ActivityLogsResponse getActivityLogs() {
        List<ActivityLog> logs = activityLogRepository.findAllByOrderByIdDesc();
        return new ActivityLogsResponse(AS_OF_DATE, logs);
    }
}

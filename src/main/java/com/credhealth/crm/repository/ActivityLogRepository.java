package com.credhealth.crm.repository;

import com.credhealth.crm.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, String> {
    List<ActivityLog> findAllByOrderByIdDesc();
}

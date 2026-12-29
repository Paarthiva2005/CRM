package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, String> {

    List<Plan> findAllByOrderByIdAsc();
}

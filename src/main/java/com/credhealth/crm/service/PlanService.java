package com.credhealth.crm.service;

import com.credhealth.crm.dto.PlansResponse;
import com.credhealth.crm.entity.Plan;
import com.credhealth.crm.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Plans & Pricing screen
@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public PlansResponse getPlans() {
        List<Plan> tiers = planRepository.findAllByOrderByIdAsc();
        return new PlansResponse(tiers);
    }
}

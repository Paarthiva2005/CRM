package com.credhealth.crm.controller;

import com.credhealth.crm.dto.PlansResponse;
import com.credhealth.crm.service.PlanService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Plans & Pricing screen: GET /api/plans (needs the Super Admin token)
@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public PlansResponse getPlans() {
        return planService.getPlans();
    }
}

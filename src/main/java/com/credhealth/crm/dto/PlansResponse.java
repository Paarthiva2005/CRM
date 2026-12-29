package com.credhealth.crm.dto;

import com.credhealth.crm.entity.Plan;

import java.util.List;

// The reply for GET /api/plans, in the frontend's PlansPayload shape: { tiers }
public record PlansResponse(
        List<Plan> tiers
) {
}

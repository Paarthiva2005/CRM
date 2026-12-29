package com.credhealth.crm.dto;

import com.credhealth.crm.entity.Demo;

import java.util.List;

// The reply for GET /api/demos, in the frontend's DemosPayload shape: { asOfDate, demos }
public record DemosResponse(
        String asOfDate,
        List<Demo> demos
) {
}

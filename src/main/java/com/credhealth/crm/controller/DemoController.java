package com.credhealth.crm.controller;

import com.credhealth.crm.dto.DemosResponse;
import com.credhealth.crm.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// The URL for the Demos screen: GET /api/demos (needs the Super Admin token)
@RestController
@RequestMapping("/api/demos")
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping
    public DemosResponse getDemos() {
        return demoService.getDemos();
    }
}

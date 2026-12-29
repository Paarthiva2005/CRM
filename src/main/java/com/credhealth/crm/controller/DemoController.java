package com.credhealth.crm.controller;

import com.credhealth.crm.dto.DemoRequest;
import com.credhealth.crm.dto.DemosResponse;
import com.credhealth.crm.entity.Demo;
import com.credhealth.crm.service.DemoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// The URLs for the Demos screen (they need the Super Admin token):
// GET /api/demos lists the demos, POST /api/demos schedules a new one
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

    // Schedule Demo: saves the demo and returns it with 201 Created
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Demo create(@Valid @RequestBody DemoRequest request) {
        return demoService.create(request);
    }
}

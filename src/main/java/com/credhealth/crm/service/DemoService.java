package com.credhealth.crm.service;

import com.credhealth.crm.dto.DemosResponse;
import com.credhealth.crm.entity.Demo;
import com.credhealth.crm.repository.DemoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Demos screen
@Service
public class DemoService {

    // The day the sample data was written for. The frontend uses it to show "Today".
    private static final String AS_OF_DATE = "2026-12-25";

    private final DemoRepository demoRepository;

    public DemoService(DemoRepository demoRepository) {
        this.demoRepository = demoRepository;
    }

    public DemosResponse getDemos() {
        List<Demo> demos = demoRepository.findAllByOrderByIdDesc();
        return new DemosResponse(AS_OF_DATE, demos);
    }
}

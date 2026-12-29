package com.credhealth.crm.service;

import com.credhealth.crm.dto.DemoRequest;
import com.credhealth.crm.dto.DemosResponse;
import com.credhealth.crm.entity.Demo;
import com.credhealth.crm.entity.Tenant;
import com.credhealth.crm.repository.DemoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

// Builds the reply for the Demos screen, and saves new demos
@Service
public class DemoService {

    private final DemoRepository demoRepository;
    private final TenantService tenantService;

    public DemoService(DemoRepository demoRepository, TenantService tenantService) {
        this.demoRepository = demoRepository;
        this.tenantService = tenantService;
    }

    public DemosResponse getDemos() {
        List<Demo> demos = demoRepository.findAllByOrderByIdDesc();
        // asOfDate is today (e.g. 2026-12-29): the frontend uses it for "Today" and "Upcoming"
        return new DemosResponse(LocalDate.now().toString(), demos);
    }

    // Saves a demo from the Schedule Demo form and returns it
    @Transactional
    public Demo create(DemoRequest request) {
        Tenant tenant = tenantService.findTenant(request.tenantId());

        // Next free id: DEM-1001, DEM-1002, ...
        long number = 1000 + demoRepository.count() + 1;
        while (demoRepository.existsById("DEM-" + number)) {
            number++;
        }

        // Empty optional fields: use the tenant's own contact details
        String contactName = isEmpty(request.contactName()) ? tenant.getContact() : request.contactName().trim();
        String phone = isEmpty(request.phone()) ? tenant.getDialCode() + " " + tenant.getMobile() : request.phone().trim();
        String remarks = isEmpty(request.remarks()) ? "Product walkthrough scheduled" : request.remarks().trim();

        Demo demo = new Demo(
                "DEM-" + number,
                request.tenantId(),
                tenant.getName(),
                TenantService.referenceId(tenant),   // e.g. #0000004
                request.date(),
                request.time().trim(),
                contactName,
                phone,
                request.assignedTo().trim(),
                "Booked",                            // a new demo is always Booked
                "Pending Demo",                      // and waiting for the demo to happen
                remarks);

        return demoRepository.save(demo);
    }

    private boolean isEmpty(String text) {
        return text == null || text.isBlank();
    }
}

package com.credhealth.crm.service;

import com.credhealth.crm.dto.RenewalsResponse;
import com.credhealth.crm.entity.Renewal;
import com.credhealth.crm.repository.RenewalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Builds the reply for the Renewals screen
@Service
public class RenewalService {

    // The day the sample data was written for, and the 7-day window it shows
    private static final String AS_OF_DATE = "25 Dec 2026";
    private static final String WINDOW_LABEL = "25 Dec 2026 – 01 Jan 2027";

    private final RenewalRepository renewalRepository;

    public RenewalService(RenewalRepository renewalRepository) {
        this.renewalRepository = renewalRepository;
    }

    public RenewalsResponse getRenewals() {
        List<Renewal> items = renewalRepository.findAllByOrderByIdAsc();
        return new RenewalsResponse(AS_OF_DATE, WINDOW_LABEL, items);
    }
}

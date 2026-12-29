package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Renewal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RenewalRepository extends JpaRepository<Renewal, String> {

    List<Renewal> findAllByOrderByIdAsc();
}

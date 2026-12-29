package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Demo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DemoRepository extends JpaRepository<Demo, String> {

    List<Demo> findAllByOrderByIdDesc();
    long countByStatus(String status);
}

package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {

    List<Subscription> findAllByOrderByIdAsc();

    long countByStatus(String status);

    long countByStatusAndCycle(String status, String cycle);
}

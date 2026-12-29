package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {

    List<Subscription> findAllByOrderByIdAsc();

    long countByStatus(String status);

    long countByStatusAndCycle(String status, String cycle);

    // For the Renewals page: subscriptions that end between two dates, soonest first
    List<Subscription> findByEndDateBetweenOrderByEndDateAscIdAsc(LocalDate from, LocalDate to);
}

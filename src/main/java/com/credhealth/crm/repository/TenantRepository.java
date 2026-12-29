package com.credhealth.crm.repository;

import com.credhealth.crm.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

    List<Tenant> findAllByOrderByIdDesc();

    long countByCreatedAtAfter(LocalDateTime moment);

    // For the Dashboard growth chart: tenants that existed before a moment
    // (tenants with no date were added before dates were saved, so they count too)
    long countByCreatedAtIsNullOrCreatedAtBefore(LocalDateTime moment);

    // For the Dashboard "Tenants by Plan" chart, e.g. countByOfferPlan("Basic")
    long countByOfferPlan(String offerPlan);
}

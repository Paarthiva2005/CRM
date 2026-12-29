package com.credhealth.crm.service;

import com.credhealth.crm.dto.DashboardMetric;
import com.credhealth.crm.dto.DashboardResponse;
import com.credhealth.crm.dto.MonthCount;
import com.credhealth.crm.dto.PlanCount;
import com.credhealth.crm.repository.DemoRepository;
import com.credhealth.crm.repository.SubscriptionRepository;
import com.credhealth.crm.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Builds the reply for the Dashboard screen by counting rows in the real tables
@Service
public class DashboardService {

    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH);

    private static final int GROWTH_MONTHS = 6;

    private final TenantRepository tenantRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final DemoRepository demoRepository;

    public DashboardService(TenantRepository tenantRepository,
                            SubscriptionRepository subscriptionRepository,
                            DemoRepository demoRepository) {
        this.tenantRepository = tenantRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.demoRepository = demoRepository;
    }

    public DashboardResponse getDashboard() {
        String reportDate = LocalDate.now().format(DAY_FORMAT);
        return new DashboardResponse(reportDate, getMetrics(), getGrowth(), getPlans());
    }

    // The 4 number cards at the top
    private List<DashboardMetric> getMetrics() {
        List<DashboardMetric> metrics = new ArrayList<>();

        long totalTenants = tenantRepository.count();
        metrics.add(new DashboardMetric("Total Tenants", totalTenants, "users", "All tenant accounts"));

        long activeSubscriptions = subscriptionRepository.countByStatus("Active");
        long annual = subscriptionRepository.countByStatusAndCycle("Active", "Yearly");
        long monthly = subscriptionRepository.countByStatusAndCycle("Active", "Monthly");
        metrics.add(new DashboardMetric("Active Subscriptions", activeSubscriptions, "active",
                annual + " annual, " + monthly + " monthly"));

        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        long newTenants = tenantRepository.countByCreatedAtAfter(sevenDaysAgo);
        metrics.add(new DashboardMetric("New Tenants This Week", newTenants, "add", "Joined in 7 days"));

        long demos = demoRepository.count();
        long completedDemos = demoRepository.countByStatus("Completed");
        metrics.add(new DashboardMetric("Demos", demos, null, completedDemos + " completed"));

        return metrics;
    }

    private List<MonthCount> getGrowth() {
        List<MonthCount> growth = new ArrayList<>();
        LocalDate firstDayOfThisMonth = LocalDate.now().withDayOfMonth(1);

        // Oldest month first, ending with this month
        for (int monthsAgo = GROWTH_MONTHS - 1; monthsAgo >= 0; monthsAgo--) {
            LocalDate month = firstDayOfThisMonth.minusMonths(monthsAgo);
            LocalDateTime startOfNextMonth = month.plusMonths(1).atStartOfDay();
            long count = tenantRepository.countByCreatedAtIsNullOrCreatedAtBefore(startOfNextMonth);
            growth.add(new MonthCount(month.format(MONTH_FORMAT), count));
        }

        return growth;
    }

    // The "Tenants by Plan" chart; names and colors are the same as the frontend's
    private List<PlanCount> getPlans() {
        List<PlanCount> plans = new ArrayList<>();
        plans.add(new PlanCount("Basic", tenantRepository.countByOfferPlan("Basic"), "#265ed6"));
        plans.add(new PlanCount("Premium", tenantRepository.countByOfferPlan("Premium"), "#7953da"));
        plans.add(new PlanCount("Professional", tenantRepository.countByOfferPlan("Professional"), "#00a68f"));
        plans.add(new PlanCount("Free Trial", tenantRepository.countByOfferPlan("Free Trial"), "#f5aa40"));
        return plans;
    }
}

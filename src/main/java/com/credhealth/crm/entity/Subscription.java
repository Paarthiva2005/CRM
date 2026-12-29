package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// One tenant's subscription to a plan, shown on the frontend's Subscriptions screen
@Entity
@Table(name = "subscriptions")
public class Subscription {

    // Ids look like "SUB-1001", the same as the frontend's sample data
    @Id
    private String id;

    // Plain text, not linked to the tenants table (the sample tenants don't exist there)
    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "reference_id", nullable = false)
    private String referenceId;

    // Basic, Premium, Professional or Free Trial
    @Column(nullable = false)
    private String plan;

    // Monthly, Yearly or 7-day trial
    @Column(nullable = false)
    private String cycle;

    // Price including GST
    @Column(name = "incl_gst", nullable = false, precision = 14, scale = 2)
    private BigDecimal inclGst;

    // Credit given (zero or negative)
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal credit;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal paid;

    // Razorpay, Cashfree or No charge
    @Column(nullable = false)
    private String gateway;

    @Column(name = "gateway_plan_id", nullable = false)
    private String gatewayPlanId;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private String owner;

    // Active, Trial active, Pending or Expired
    @Column(nullable = false)
    private String status;

    // Renewal, Trial or New
    @Column(nullable = false)
    private String kind;

    // Empty constructor: JPA needs it to load rows from the database
    public Subscription() {
    }

    // All fields: used to save the sample rows in one line each
    public Subscription(String id, String tenantId, String businessName, String referenceId, String plan,
                        String cycle, BigDecimal inclGst, BigDecimal credit, BigDecimal paid, String gateway,
                        String gatewayPlanId, LocalDate startDate, LocalDate endDate, String owner,
                        String status, String kind) {
        this.id = id;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.referenceId = referenceId;
        this.plan = plan;
        this.cycle = cycle;
        this.inclGst = inclGst;
        this.credit = credit;
        this.paid = paid;
        this.gateway = gateway;
        this.gatewayPlanId = gatewayPlanId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.owner = owner;
        this.status = status;
        this.kind = kind;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }

    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }

    public String getCycle() { return cycle; }
    public void setCycle(String cycle) { this.cycle = cycle; }

    public BigDecimal getInclGst() { return inclGst; }
    public void setInclGst(BigDecimal inclGst) { this.inclGst = inclGst; }

    public BigDecimal getCredit() { return credit; }
    public void setCredit(BigDecimal credit) { this.credit = credit; }

    public BigDecimal getPaid() { return paid; }
    public void setPaid(BigDecimal paid) { this.paid = paid; }

    public String getGateway() { return gateway; }
    public void setGateway(String gateway) { this.gateway = gateway; }

    public String getGatewayPlanId() { return gatewayPlanId; }
    public void setGatewayPlanId(String gatewayPlanId) { this.gatewayPlanId = gatewayPlanId; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getKind() { return kind; }
    public void setKind(String kind) { this.kind = kind; }
}

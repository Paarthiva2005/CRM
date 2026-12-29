package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// One money movement in a tenant's wallet (a recharge or a debit), shown under Subscriptions
@Entity
@Table(name = "wallet_transactions")
public class WalletTransaction {

    // Ids look like "WTX-90821", the same as the frontend's sample data
    @Id
    private String id;

    // Plain text, not linked to the tenants table (the sample tenants don't exist there)
    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "reference_id", nullable = false)
    private String referenceId;

    @Column(nullable = false)
    private LocalDate date;

    // e.g. "04:30 PM"
    @Column(nullable = false)
    private String time;

    // Recharge or Debit
    @Column(nullable = false)
    private String type;

    // e.g. "Wallet recharge", "Bureau charge"
    @Column(nullable = false)
    private String purpose;

    @Column(length = 500)
    private String description;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal amount;

    // Wallet balance after this transaction
    @Column(name = "balance_after", nullable = false, precision = 14, scale = 2)
    private BigDecimal balanceAfter;

    // e.g. Razorpay, Cashfree, Direct deposit, Wallet
    @Column(nullable = false)
    private String method;

    // Super Admin, Tenant Admin or System
    @Column(name = "performed_by_role", nullable = false)
    private String performedByRole;

    @Column(name = "performed_by_name", nullable = false)
    private String performedByName;

    // Success, Failed or Pending
    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String owner;

    // Empty constructor: JPA needs it to load rows from the database
    public WalletTransaction() {
    }

    // All fields: used to save the sample rows in one line each
    public WalletTransaction(String id, String tenantId, String businessName, String referenceId, LocalDate date,
                             String time, String type, String purpose, String description, BigDecimal amount,
                             BigDecimal balanceAfter, String method, String performedByRole,
                             String performedByName, String status, String owner) {
        this.id = id;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.referenceId = referenceId;
        this.date = date;
        this.time = time;
        this.type = type;
        this.purpose = purpose;
        this.description = description;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.method = method;
        this.performedByRole = performedByRole;
        this.performedByName = performedByName;
        this.status = status;
        this.owner = owner;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getPerformedByRole() { return performedByRole; }
    public void setPerformedByRole(String performedByRole) { this.performedByRole = performedByRole; }

    public String getPerformedByName() { return performedByName; }
    public void setPerformedByName(String performedByName) { this.performedByName = performedByName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
}

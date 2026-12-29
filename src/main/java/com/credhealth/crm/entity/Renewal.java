package com.credhealth.crm.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// One subscription that is about to expire, shown on the frontend's Renewals screen
@Entity
@Table(name = "renewals")
// Leave empty optional fields out of the JSON, like the frontend's sample data does
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Renewal {

    // Ids look like "REN-101", the same as the frontend's sample data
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

    // Monthly, Yearly or 7 days
    @Column(nullable = false)
    private String cycle;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    // Days until expiry (0 = today), copied from the sample data
    @Column(name = "days_left", nullable = false)
    private Integer daysLeft;

    // Price including GST
    @Column(name = "incl_gst", nullable = false, precision = 14, scale = 2)
    private BigDecimal inclGst;

    // Notified, Not notified or Scheduled
    @Column(name = "reminder_status", nullable = false)
    private String reminderStatus;

    // Optional: WhatsApp, Email, SMS or Scheduled
    @Column(name = "last_reminder_channel")
    private String lastReminderChannel;

    // Optional: e.g. "2 hours ago"
    @Column(name = "last_reminder_time")
    private String lastReminderTime;

    // Empty constructor: JPA needs it to load rows from the database
    public Renewal() {
    }

    // All fields: used to save the sample rows in one line each
    public Renewal(String id, String tenantId, String businessName, String referenceId, String plan,
                   String cycle, LocalDate expiryDate, Integer daysLeft, BigDecimal inclGst,
                   String reminderStatus, String lastReminderChannel, String lastReminderTime) {
        this.id = id;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.referenceId = referenceId;
        this.plan = plan;
        this.cycle = cycle;
        this.expiryDate = expiryDate;
        this.daysLeft = daysLeft;
        this.inclGst = inclGst;
        this.reminderStatus = reminderStatus;
        this.lastReminderChannel = lastReminderChannel;
        this.lastReminderTime = lastReminderTime;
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

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public Integer getDaysLeft() { return daysLeft; }
    public void setDaysLeft(Integer daysLeft) { this.daysLeft = daysLeft; }

    public BigDecimal getInclGst() { return inclGst; }
    public void setInclGst(BigDecimal inclGst) { this.inclGst = inclGst; }

    public String getReminderStatus() { return reminderStatus; }
    public void setReminderStatus(String reminderStatus) { this.reminderStatus = reminderStatus; }

    public String getLastReminderChannel() { return lastReminderChannel; }
    public void setLastReminderChannel(String lastReminderChannel) { this.lastReminderChannel = lastReminderChannel; }

    public String getLastReminderTime() { return lastReminderTime; }
    public void setLastReminderTime(String lastReminderTime) { this.lastReminderTime = lastReminderTime; }
}

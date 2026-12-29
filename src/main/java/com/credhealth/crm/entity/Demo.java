package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

// One product demo booked with a tenant, shown on the frontend's Demos screen
@Entity
@Table(name = "demos")
public class Demo {

    // Ids look like "DEM-1012", the same as the frontend's sample data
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

    // e.g. "03:00 PM"
    @Column(nullable = false)
    private String time;

    @Column(name = "contact_name", nullable = false)
    private String contactName;

    @Column(nullable = false)
    private String phone;

    @Column(name = "assigned_to", nullable = false)
    private String assignedTo;

    // Booked, Assigned or Completed
    @Column(nullable = false)
    private String status;

    // Ready to Convert, Under Review, Pending Demo, Interested or Not Interested
    @Column(nullable = false)
    private String intent;

    @Column(length = 500)
    private String remarks;

    // Empty constructor: JPA needs it to load rows from the database
    public Demo() {
    }

    // All fields: used to save the sample rows in one line each
    public Demo(String id, String tenantId, String businessName, String referenceId, LocalDate date,
                String time, String contactName, String phone, String assignedTo, String status,
                String intent, String remarks) {
        this.id = id;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.referenceId = referenceId;
        this.date = date;
        this.time = time;
        this.contactName = contactName;
        this.phone = phone;
        this.assignedTo = assignedTo;
        this.status = status;
        this.intent = intent;
        this.remarks = remarks;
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

    public String getContactName() { return contactName; }
    public void setContactName(String contactName) { this.contactName = contactName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getIntent() { return intent; }
    public void setIntent(String intent) { this.intent = intent; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}

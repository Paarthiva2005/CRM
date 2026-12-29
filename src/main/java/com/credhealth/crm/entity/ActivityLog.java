package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

// One recorded action (who did what, when), shown on the frontend's Audit Logs screen
@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    // Ids look like "AUD-1012", the same as the frontend's sample data
    @Id
    private String id;

    // Plain text, not linked to the tenants table (the sample tenants don't exist there)
    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "tenant_name", nullable = false)
    private String tenantName;

    // Subscription or Wallet
    @Column(nullable = false)
    private String module;

    // e.g. "Plan upgraded", "Wallet recharge"
    @Column(nullable = false)
    private String action;

    @Column(nullable = false, length = 500)
    private String detail;

    // Super Admin, Tenant Admin or System
    @Column(nullable = false)
    private String role;

    @Column(name = "actor_name", nullable = false)
    private String actorName;

    @Column(nullable = false)
    private LocalDate date;

    // e.g. "11:30 AM"
    @Column(nullable = false)
    private String time;

    // Success, Failed or Warning
    @Column(nullable = false)
    private String status;

    // e.g. "Admin Portal", "Scheduled Job"
    @Column(nullable = false, length = 500)
    private String source;

    // Empty constructor: JPA needs it to load rows from the database
    public ActivityLog() {
    }

    // All fields: used to save the sample rows in one line each
    public ActivityLog(String id, String tenantId, String tenantName, String module, String action, String detail,
                       String role, String actorName, LocalDate date, String time, String status, String source) {
        this.id = id;
        this.tenantId = tenantId;
        this.tenantName = tenantName;
        this.module = module;
        this.action = action;
        this.detail = detail;
        this.role = role;
        this.actorName = actorName;
        this.date = date;
        this.time = time;
        this.status = status;
        this.source = source;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }

    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getActorName() { return actorName; }
    public void setActorName(String actorName) { this.actorName = actorName; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}

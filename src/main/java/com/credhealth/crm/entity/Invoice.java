package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// One invoice sent to a tenant, shown on the frontend's Billing & Invoices screen
@Entity
@Table(name = "invoices")
public class Invoice {

    // Ids look like "INV-1012", the same as the frontend's sample data
    @Id
    private String id;

    @Column(name = "invoice_number", nullable = false)
    private String invoiceNumber;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "account_id", nullable = false)
    private String accountId;

    @Column(nullable = false)
    private String gstin;

    // Basic, Premium or Professional
    @Column(nullable = false)
    private String plan;

    // Monthly or Yearly
    @Column(nullable = false)
    private String cycle;

    // Price before GST
    @Column(name = "base_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal baseAmount;

    @Column(name = "gst_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal gstAmount;

    @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "invoice_date", nullable = false)
    private LocalDate invoiceDate;

    // Paid, Unpaid or Overdue
    @Column(nullable = false)
    private String status;

    // Empty constructor: JPA needs it to load rows from the database
    public Invoice() {
    }

    // All fields: used to save the sample rows in one line each
    public Invoice(String id, String invoiceNumber, String tenantId, String businessName, String accountId,
                   String gstin, String plan, String cycle, BigDecimal baseAmount, BigDecimal gstAmount,
                   BigDecimal totalAmount, LocalDate invoiceDate, String status) {
        this.id = id;
        this.invoiceNumber = invoiceNumber;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.accountId = accountId;
        this.gstin = gstin;
        this.plan = plan;
        this.cycle = cycle;
        this.baseAmount = baseAmount;
        this.gstAmount = gstAmount;
        this.totalAmount = totalAmount;
        this.invoiceDate = invoiceDate;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public String getGstin() { return gstin; }
    public void setGstin(String gstin) { this.gstin = gstin; }

    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }

    public String getCycle() { return cycle; }
    public void setCycle(String cycle) { this.cycle = cycle; }

    public BigDecimal getBaseAmount() { return baseAmount; }
    public void setBaseAmount(BigDecimal baseAmount) { this.baseAmount = baseAmount; }

    public BigDecimal getGstAmount() { return gstAmount; }
    public void setGstAmount(BigDecimal gstAmount) { this.gstAmount = gstAmount; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.credhealth.crm.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// A client company (tenant) shown on the frontend's Tenants screen
@Entity
@Table(name = "tenants")
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String digits;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String remark;

    @Column(nullable = false)
    private String owner;

    @Column(nullable = false)
    private Integer used;

    @Column(nullable = false)
    private Integer seats;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal wallet;

    @Column(nullable = false)
    private Integer days;

    // Chosen offer (plan + price)
    @Column(name = "offer_plan", nullable = false)
    private String offerPlan;

    @Column(name = "offer_cycle", nullable = false)
    private String offerCycle;

    @Column(name = "offer_base", nullable = false, precision = 14, scale = 2)
    private BigDecimal offerBase;

    @Column(name = "offer_tax", nullable = false, precision = 14, scale = 2)
    private BigDecimal offerTax;

    // Contact details (all empty when the tenant has no details)
    private String contact;
    private String mobile;

    @Column(name = "dial_code")
    private String dialCode;

    private String email;
    private String gstin;
    private String city;
    private String region;

    @Column(length = 500)
    private String address;

    @Column(name = "api_access")
    private Boolean apiAccess;

    // When the tenant was added. Used by the Dashboard ("New Tenants This Week" and the growth chart).
    // Tenants added before this column existed have no date (null).
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Runs just before a new tenant is saved for the first time
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDigits() { return digits; }
    public void setDigits(String digits) { this.digits = digits; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public Integer getUsed() { return used; }
    public void setUsed(Integer used) { this.used = used; }

    public Integer getSeats() { return seats; }
    public void setSeats(Integer seats) { this.seats = seats; }

    public BigDecimal getWallet() { return wallet; }
    public void setWallet(BigDecimal wallet) { this.wallet = wallet; }

    public Integer getDays() { return days; }
    public void setDays(Integer days) { this.days = days; }

    public String getOfferPlan() { return offerPlan; }
    public void setOfferPlan(String offerPlan) { this.offerPlan = offerPlan; }

    public String getOfferCycle() { return offerCycle; }
    public void setOfferCycle(String offerCycle) { this.offerCycle = offerCycle; }

    public BigDecimal getOfferBase() { return offerBase; }
    public void setOfferBase(BigDecimal offerBase) { this.offerBase = offerBase; }

    public BigDecimal getOfferTax() { return offerTax; }
    public void setOfferTax(BigDecimal offerTax) { this.offerTax = offerTax; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getDialCode() { return dialCode; }
    public void setDialCode(String dialCode) { this.dialCode = dialCode; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGstin() { return gstin; }
    public void setGstin(String gstin) { this.gstin = gstin; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Boolean getApiAccess() { return apiAccess; }
    public void setApiAccess(Boolean apiAccess) { this.apiAccess = apiAccess; }
}

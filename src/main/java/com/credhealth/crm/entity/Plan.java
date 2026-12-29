package com.credhealth.crm.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

// One pricing plan (e.g. Basic Monthly), shown on the frontend's Plans & Pricing screen
@Entity
@Table(name = "plans")
// Leave empty optional fields out of the JSON, like the frontend's sample data does
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Plan {

    // Ids look like "PLN-001", the same as the frontend's sample data
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    // Free, Basic, Premium, Professional or Enterprise
    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String cycle;

    @Column(name = "base_price", nullable = false, precision = 14, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "duration_days", nullable = false)
    private Integer durationDays;

    @Column(name = "gst_applies", nullable = false)
    private Boolean gstApplies;

    // GST percentage, e.g. 18
    @Column(name = "gst_rate", nullable = false)
    private Integer gstRate;

    @Column(name = "active_tenants", nullable = false)
    private Integer activeTenants;

    @Column(nullable = false)
    private String status;

    // Everything below is optional

    @Column(length = 500)
    private String description;

    // indigo, purple, blue, teal or amber
    @Column(name = "color_theme")
    private String colorTheme;

    @Column(name = "custom_color")
    private String customColor;

    @Column(name = "icon_name")
    private String iconName;

    // public or internal
    private String visibility;

    @Column(name = "include_trial")
    private Boolean includeTrial;

    @Column(name = "trial_days")
    private Integer trialDays;

    private Integer seats;

    @Column(name = "unlimited_seats")
    private Boolean unlimitedSeats;

    // e.g. "500 reports/mo"
    @Column(name = "bureau_limit")
    private String bureauLimit;

    @Column(name = "wallet_min_balance", precision = 14, scale = 2)
    private BigDecimal walletMinBalance;

    // Feature ids like "bureauApi", "whatsapp". Saved in their own small table, plan_features.
    // EAGER: load them together with the plan. OrderColumn: keep them in the order they were saved.
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "plan_features", joinColumns = @JoinColumn(name = "plan_id"))
    @OrderColumn(name = "position")
    @Column(name = "feature")
    private List<String> features;

    // e.g. "12 Dec 2026"
    @Column(name = "updated_at")
    private String updatedAt;

    // Empty constructor: JPA needs it to load rows from the database
    public Plan() {
    }

    // All fields: used to save the sample rows
    public Plan(String id, String name, String type, String cycle, BigDecimal basePrice, Integer durationDays,
                Boolean gstApplies, Integer gstRate, Integer activeTenants, String status, String description,
                String colorTheme, String customColor, String iconName, String visibility, Boolean includeTrial,
                Integer trialDays, Integer seats, Boolean unlimitedSeats, String bureauLimit,
                BigDecimal walletMinBalance, List<String> features, String updatedAt) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.cycle = cycle;
        this.basePrice = basePrice;
        this.durationDays = durationDays;
        this.gstApplies = gstApplies;
        this.gstRate = gstRate;
        this.activeTenants = activeTenants;
        this.status = status;
        this.description = description;
        this.colorTheme = colorTheme;
        this.customColor = customColor;
        this.iconName = iconName;
        this.visibility = visibility;
        this.includeTrial = includeTrial;
        this.trialDays = trialDays;
        this.seats = seats;
        this.unlimitedSeats = unlimitedSeats;
        this.bureauLimit = bureauLimit;
        this.walletMinBalance = walletMinBalance;
        this.features = features;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCycle() { return cycle; }
    public void setCycle(String cycle) { this.cycle = cycle; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }

    public Boolean getGstApplies() { return gstApplies; }
    public void setGstApplies(Boolean gstApplies) { this.gstApplies = gstApplies; }

    public Integer getGstRate() { return gstRate; }
    public void setGstRate(Integer gstRate) { this.gstRate = gstRate; }

    public Integer getActiveTenants() { return activeTenants; }
    public void setActiveTenants(Integer activeTenants) { this.activeTenants = activeTenants; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getColorTheme() { return colorTheme; }
    public void setColorTheme(String colorTheme) { this.colorTheme = colorTheme; }

    public String getCustomColor() { return customColor; }
    public void setCustomColor(String customColor) { this.customColor = customColor; }

    public String getIconName() { return iconName; }
    public void setIconName(String iconName) { this.iconName = iconName; }

    public String getVisibility() { return visibility; }
    public void setVisibility(String visibility) { this.visibility = visibility; }

    public Boolean getIncludeTrial() { return includeTrial; }
    public void setIncludeTrial(Boolean includeTrial) { this.includeTrial = includeTrial; }

    public Integer getTrialDays() { return trialDays; }
    public void setTrialDays(Integer trialDays) { this.trialDays = trialDays; }

    public Integer getSeats() { return seats; }
    public void setSeats(Integer seats) { this.seats = seats; }

    public Boolean getUnlimitedSeats() { return unlimitedSeats; }
    public void setUnlimitedSeats(Boolean unlimitedSeats) { this.unlimitedSeats = unlimitedSeats; }

    public String getBureauLimit() { return bureauLimit; }
    public void setBureauLimit(String bureauLimit) { this.bureauLimit = bureauLimit; }

    public BigDecimal getWalletMinBalance() { return walletMinBalance; }
    public void setWalletMinBalance(BigDecimal walletMinBalance) { this.walletMinBalance = walletMinBalance; }

    public List<String> getFeatures() { return features; }
    public void setFeatures(List<String> features) { this.features = features; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}

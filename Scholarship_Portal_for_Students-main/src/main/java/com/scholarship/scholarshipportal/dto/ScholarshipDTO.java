package com.scholarship.scholarshipportal.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

import com.scholarship.scholarshipportal.util.ScholarshipLinkUtils;

public class ScholarshipDTO {
    private Long id;
    @NotBlank
    private String title;
    private String description;
    private Double minCgpa;
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal maxIncome;
    private String category;
    @NotNull
    private BigDecimal amount;
    @NotNull
    @Future
    private LocalDate deadline;
    private String createdBy; // username
    private String applicationLink;
    private String provider;
    private Integer awardCount;
    private Boolean isActive;
    private LocalDate applicationDeadline;
    private LocalDate applicationStartDate;
    private java.time.LocalDateTime createdAt;

    public String getApplicationLink() { return applicationLink; }
    public void setApplicationLink(String applicationLink) { this.applicationLink = ScholarshipLinkUtils.normalize(applicationLink, provider); }
    
    public String getProvider() { return provider; }
    public void setProvider(String provider) {
        this.provider = provider;
        this.applicationLink = ScholarshipLinkUtils.normalize(applicationLink, provider);
    }
    
    public Integer getAwardCount() { return awardCount; }
    public void setAwardCount(Integer awardCount) { this.awardCount = awardCount; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDate getApplicationDeadline() { return applicationDeadline; }
    public void setApplicationDeadline(LocalDate applicationDeadline) { this.applicationDeadline = applicationDeadline; }

    public LocalDate getApplicationStartDate() { return applicationStartDate; }
    public void setApplicationStartDate(LocalDate applicationStartDate) { this.applicationStartDate = applicationStartDate; }

    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.time.LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getMinCgpa() {
        return minCgpa;
    }

    public void setMinCgpa(Double minCgpa) {
        this.minCgpa = minCgpa;
    }

    public BigDecimal getMaxIncome() {
        return maxIncome;
    }

    public void setMaxIncome(BigDecimal maxIncome) {
        this.maxIncome = maxIncome;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}

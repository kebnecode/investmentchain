package com.investmentchain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "investment_plans")
public class InvestmentPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(name = "min_amount_naira", precision = 19, scale = 2)
    private BigDecimal minAmountNaira;

    @Column(name = "max_amount_naira", precision = 19, scale = 2)
    private BigDecimal maxAmountNaira;

    @Column(name = "min_amount_ethereum", precision = 19, scale = 8)
    private BigDecimal minAmountEthereum;

    @Column(name = "max_amount_ethereum", precision = 19, scale = 8)
    private BigDecimal maxAmountEthereum;

    @Column(name = "interest_rate", precision = 5, scale = 2)
    private BigDecimal interestRate;

    @Column(name = "duration_days")
    private Integer durationDays;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "investmentPlan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Investment> investments;

    // Constructors
    public InvestmentPlan() {}

    public InvestmentPlan(String name, String description, BigDecimal minAmountNaira, 
                         BigDecimal maxAmountNaira, BigDecimal minAmountEthereum, 
                         BigDecimal maxAmountEthereum, BigDecimal interestRate, Integer durationDays) {
        this.name = name;
        this.description = description;
        this.minAmountNaira = minAmountNaira;
        this.maxAmountNaira = maxAmountNaira;
        this.minAmountEthereum = minAmountEthereum;
        this.maxAmountEthereum = maxAmountEthereum;
        this.interestRate = interestRate;
        this.durationDays = durationDays;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getMinAmountNaira() { return minAmountNaira; }
    public void setMinAmountNaira(BigDecimal minAmountNaira) { this.minAmountNaira = minAmountNaira; }

    public BigDecimal getMaxAmountNaira() { return maxAmountNaira; }
    public void setMaxAmountNaira(BigDecimal maxAmountNaira) { this.maxAmountNaira = maxAmountNaira; }

    public BigDecimal getMinAmountEthereum() { return minAmountEthereum; }
    public void setMinAmountEthereum(BigDecimal minAmountEthereum) { this.minAmountEthereum = minAmountEthereum; }

    public BigDecimal getMaxAmountEthereum() { return maxAmountEthereum; }
    public void setMaxAmountEthereum(BigDecimal maxAmountEthereum) { this.maxAmountEthereum = maxAmountEthereum; }

    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }

    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<Investment> getInvestments() { return investments; }
    public void setInvestments(List<Investment> investments) { this.investments = investments; }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
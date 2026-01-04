package com.investmentchain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "investments")
public class Investment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    private InvestmentPlan investmentPlan;

    @Column(name = "amount_naira", precision = 19, scale = 2)
    private BigDecimal amountNaira;

    @Column(name = "amount_ethereum", precision = 19, scale = 8)
    private BigDecimal amountEthereum;

    @Column(name = "currency_type", nullable = false)
    private String currencyType; // "NAIRA" or "ETHEREUM"

    @Column(name = "expected_return", precision = 19, scale = 2)
    private BigDecimal expectedReturn;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Column(name = "status")
    private String status; // "ACTIVE", "COMPLETED", "CANCELLED"

    @Column(name = "transaction_hash")
    private String transactionHash;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Investment() {}

    public Investment(User user, InvestmentPlan investmentPlan, BigDecimal amount, String currencyType) {
        this.user = user;
        this.investmentPlan = investmentPlan;
        this.currencyType = currencyType;
        this.status = "ACTIVE";
        this.startDate = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        
        if ("NAIRA".equals(currencyType)) {
            this.amountNaira = amount;
            this.amountEthereum = BigDecimal.ZERO;
        } else {
            this.amountEthereum = amount;
            this.amountNaira = BigDecimal.ZERO;
        }
        
        // Calculate expected return based on interest rate and duration
        calculateExpectedReturn();
    }

    // Method to calculate expected return
    private void calculateExpectedReturn() {
        BigDecimal principal = "NAIRA".equals(currencyType) ? amountNaira : amountEthereum;
        BigDecimal dailyRate = investmentPlan.getInterestRate().divide(new BigDecimal("100"))
                                             .divide(new BigDecimal("365"), 8, BigDecimal.ROUND_HALF_UP);
        BigDecimal totalInterest = principal.multiply(dailyRate)
                                           .multiply(new BigDecimal(investmentPlan.getDurationDays()));
        
        this.expectedReturn = principal.add(totalInterest);
        
        // Set end date
        this.endDate = startDate.plusDays(investmentPlan.getDurationDays());
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public InvestmentPlan getInvestmentPlan() { return investmentPlan; }
    public void setInvestmentPlan(InvestmentPlan investmentPlan) { this.investmentPlan = investmentPlan; }

    public BigDecimal getAmountNaira() { return amountNaira; }
    public void setAmountNaira(BigDecimal amountNaira) { this.amountNaira = amountNaira; }

    public BigDecimal getAmountEthereum() { return amountEthereum; }
    public void setAmountEthereum(BigDecimal amountEthereum) { this.amountEthereum = amountEthereum; }

    public String getCurrencyType() { return currencyType; }
    public void setCurrencyType(String currencyType) { this.currencyType = currencyType; }

    public BigDecimal getExpectedReturn() { return expectedReturn; }
    public void setExpectedReturn(BigDecimal expectedReturn) { this.expectedReturn = expectedReturn; }

    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }

    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTransactionHash() { return transactionHash; }
    public void setTransactionHash(String transactionHash) { this.transactionHash = transactionHash; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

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
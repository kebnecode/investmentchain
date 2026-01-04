package com.investmentchain.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class InvestmentRequest {
    @NotNull(message = "Plan ID is required")
    private Long planId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotNull(message = "Currency type is required")
    private String currencyType; // "NAIRA" or "ETHEREUM"

    // Constructors
    public InvestmentRequest() {}

    public InvestmentRequest(Long planId, BigDecimal amount, String currencyType) {
        this.planId = planId;
        this.amount = amount;
        this.currencyType = currencyType;
    }

    // Getters and Setters
    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrencyType() { return currencyType; }
    public void setCurrencyType(String currencyType) { this.currencyType = currencyType; }
}
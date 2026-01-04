package com.investmentchain.config;

import com.investmentchain.entity.InvestmentPlan;
import com.investmentchain.service.InvestmentPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private InvestmentPlanService investmentPlanService;

    @Override
    public void run(String... args) throws Exception {
        // Check if investment plans already exist
        if (investmentPlanService.getAllPlans().isEmpty()) {
            // Create sample investment plans
            createSampleInvestmentPlans();
        }
    }

    private void createSampleInvestmentPlans() {
        // Plan 1: Starter Plan
        InvestmentPlan starterPlan = new InvestmentPlan();
        starterPlan.setName("Starter Plan");
        starterPlan.setDescription("Perfect for beginners. Low minimum investment with moderate returns.");
        starterPlan.setMinAmountNaira(new BigDecimal("50000")); // 50,000 Naira
        starterPlan.setMaxAmountNaira(new BigDecimal("200000")); // 200,000 Naira
        starterPlan.setMinAmountEthereum(new BigDecimal("0.01")); // 0.01 ETH
        starterPlan.setMaxAmountEthereum(new BigDecimal("0.1")); // 0.1 ETH
        starterPlan.setInterestRate(new BigDecimal("12.5")); // 12.5% interest
        starterPlan.setDurationDays(30); // 30 days
        starterPlan.setIsActive(true);
        investmentPlanService.createPlan(starterPlan);

        // Plan 2: Growth Plan
        InvestmentPlan growthPlan = new InvestmentPlan();
        growthPlan.setName("Growth Plan");
        growthPlan.setDescription("Ideal for growing your investment portfolio with higher returns.");
        growthPlan.setMinAmountNaira(new BigDecimal("250000")); // 250,000 Naira
        growthPlan.setMaxAmountNaira(new BigDecimal("1000000")); // 1,000,000 Naira
        growthPlan.setMinAmountEthereum(new BigDecimal("0.15")); // 0.15 ETH
        growthPlan.setMaxAmountEthereum(new BigDecimal("0.5")); // 0.5 ETH
        growthPlan.setInterestRate(new BigDecimal("18.0")); // 18% interest
        growthPlan.setDurationDays(90); // 90 days
        growthPlan.setIsActive(true);
        investmentPlanService.createPlan(growthPlan);

        // Plan 3: Premium Plan
        InvestmentPlan premiumPlan = new InvestmentPlan();
        premiumPlan.setName("Premium Plan");
        premiumPlan.setDescription("High-value investment plan for maximum returns.");
        premiumPlan.setMinAmountNaira(new BigDecimal("1500000")); // 1,500,000 Naira
        premiumPlan.setMaxAmountNaira(new BigDecimal("5000000")); // 5,000,000 Naira
        premiumPlan.setMinAmountEthereum(new BigDecimal("1.0")); // 1.0 ETH
        premiumPlan.setMaxAmountEthereum(new BigDecimal("5.0")); // 5.0 ETH
        premiumPlan.setInterestRate(new BigDecimal("24.5")); // 24.5% interest
        premiumPlan.setDurationDays(180); // 180 days
        premiumPlan.setIsActive(true);
        investmentPlanService.createPlan(premiumPlan);
    }
}
package com.investmentchain.service;

import com.investmentchain.entity.InvestmentPlan;
import com.investmentchain.repository.InvestmentPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvestmentPlanService {

    @Autowired
    private InvestmentPlanRepository investmentPlanRepository;

    public List<InvestmentPlan> getAllActivePlans() {
        return investmentPlanRepository.findByIsActiveTrue();
    }

    public List<InvestmentPlan> getAllPlans() {
        return investmentPlanRepository.findAll();
    }

    public Optional<InvestmentPlan> getPlanById(Long id) {
        return investmentPlanRepository.findById(id);
    }

    public InvestmentPlan createPlan(InvestmentPlan investmentPlan) {
        return investmentPlanRepository.save(investmentPlan);
    }

    public InvestmentPlan updatePlan(Long id, InvestmentPlan investmentPlanDetails) {
        InvestmentPlan investmentPlan = investmentPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investment plan not found with id: " + id));

        investmentPlan.setName(investmentPlanDetails.getName());
        investmentPlan.setDescription(investmentPlanDetails.getDescription());
        investmentPlan.setMinAmountNaira(investmentPlanDetails.getMinAmountNaira());
        investmentPlan.setMaxAmountNaira(investmentPlanDetails.getMaxAmountNaira());
        investmentPlan.setMinAmountEthereum(investmentPlanDetails.getMinAmountEthereum());
        investmentPlan.setMaxAmountEthereum(investmentPlanDetails.getMaxAmountEthereum());
        investmentPlan.setInterestRate(investmentPlanDetails.getInterestRate());
        investmentPlan.setDurationDays(investmentPlanDetails.getDurationDays());
        investmentPlan.setIsActive(investmentPlanDetails.getIsActive());

        return investmentPlanRepository.save(investmentPlan);
    }

    public void deletePlan(Long id) {
        InvestmentPlan investmentPlan = investmentPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investment plan not found with id: " + id));
        investmentPlanRepository.delete(investmentPlan);
    }
}
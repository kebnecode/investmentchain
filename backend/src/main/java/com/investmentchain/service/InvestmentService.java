package com.investmentchain.service;

import com.investmentchain.entity.Investment;
import com.investmentchain.entity.InvestmentPlan;
import com.investmentchain.entity.Transaction;
import com.investmentchain.entity.User;
import com.investmentchain.repository.InvestmentRepository;
import com.investmentchain.repository.InvestmentPlanRepository;
import com.investmentchain.repository.TransactionRepository;
import com.investmentchain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InvestmentService {

    @Autowired
    private InvestmentRepository investmentRepository;

    @Autowired
    private InvestmentPlanRepository investmentPlanRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Investment createInvestment(Long userId, Long planId, BigDecimal amount, String currencyType) {
        // Validate user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // Validate investment plan
        InvestmentPlan investmentPlan = investmentPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Investment plan not found with id: " + planId));

        // Validate amount based on plan constraints
        validateAmount(amount, investmentPlan, currencyType);

        // Create investment
        Investment investment = new Investment(user, investmentPlan, amount, currencyType.toUpperCase());
        Investment savedInvestment = investmentRepository.save(investment);

        // Create transaction record
        Transaction transaction = new Transaction(user, "INVESTMENT", currencyType.toUpperCase());
        transaction.setAmountNaira("NAIRA".equals(currencyType.toUpperCase()) ? amount : BigDecimal.ZERO);
        transaction.setAmountEthereum("ETHEREUM".equals(currencyType.toUpperCase()) ? amount : BigDecimal.ZERO);
        transaction.setStatus("SUCCESS");
        transaction.setDescription("Investment in " + investmentPlan.getName());
        transactionRepository.save(transaction);

        return savedInvestment;
    }

    private void validateAmount(BigDecimal amount, InvestmentPlan plan, String currencyType) {
        if ("NAIRA".equalsIgnoreCase(currencyType)) {
            if (amount.compareTo(plan.getMinAmountNaira()) < 0) {
                throw new RuntimeException("Amount is below minimum investment amount of " + plan.getMinAmountNaira() + " NGN");
            }
            if (amount.compareTo(plan.getMaxAmountNaira()) > 0) {
                throw new RuntimeException("Amount exceeds maximum investment amount of " + plan.getMaxAmountNaira() + " NGN");
            }
        } else if ("ETHEREUM".equalsIgnoreCase(currencyType)) {
            if (amount.compareTo(plan.getMinAmountEthereum()) < 0) {
                throw new RuntimeException("Amount is below minimum investment amount of " + plan.getMinAmountEthereum() + " ETH");
            }
            if (amount.compareTo(plan.getMaxAmountEthereum()) > 0) {
                throw new RuntimeException("Amount exceeds maximum investment amount of " + plan.getMaxAmountEthereum() + " ETH");
            }
        } else {
            throw new RuntimeException("Invalid currency type: " + currencyType);
        }
    }

    public List<Investment> getUserInvestments(Long userId) {
        return investmentRepository.findByUserId(userId);
    }

    public List<Investment> getUserActiveInvestments(Long userId) {
        return investmentRepository.findByUserIdAndStatus(userId, "ACTIVE");
    }

    public Optional<Investment> getInvestmentById(Long id) {
        return investmentRepository.findById(id);
    }

    public Investment updateInvestmentStatus(Long investmentId, String status) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new RuntimeException("Investment not found with id: " + investmentId));

        investment.setStatus(status);
        return investmentRepository.save(investment);
    }
}
package com.investmentchain.controller;

import com.investmentchain.dto.InvestmentRequest;
import com.investmentchain.entity.Investment;
import com.investmentchain.entity.User;
import com.investmentchain.repository.UserRepository;
import com.investmentchain.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/investments")
@CrossOrigin(origins = "*")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createInvestment(@RequestBody InvestmentRequest request) {
        
        try {
            // Get the authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = authentication.getName();
            
            // In a real application, you would get the user ID from the database
            // For this example, we'll use a placeholder method
            // In a real app, you'd have a method to get user ID by email
            Long userId = getUserIdFromEmail(userEmail); // This needs to be implemented
            
            Investment investment = investmentService.createInvestment(userId, request.getPlanId(), request.getAmount(), request.getCurrencyType());
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Investment created successfully");
            response.put("investment", investment);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<List<Investment>> getUserInvestments() {
        try {
            // Get the authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = authentication.getName();
            
            // In a real application, you would get the user ID from the database
            Long userId = getUserIdFromEmail(userEmail); // This needs to be implemented
            
            List<Investment> investments = investmentService.getUserInvestments(userId);
            return ResponseEntity.ok(investments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/active")
    public ResponseEntity<List<Investment>> getUserActiveInvestments() {
        try {
            // Get the authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = authentication.getName();
            
            // In a real application, you would get the user ID from the database
            Long userId = getUserIdFromEmail(userEmail); // This needs to be implemented
            
            List<Investment> investments = investmentService.getUserActiveInvestments(userId);
            return ResponseEntity.ok(investments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    private Long getUserIdFromEmail(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found with email: " + email);
        }
        return user.get().getId();
    }
}
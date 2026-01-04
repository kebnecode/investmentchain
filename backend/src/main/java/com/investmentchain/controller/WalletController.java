package com.investmentchain.controller;

import com.investmentchain.dto.WalletConnectionRequest;
import com.investmentchain.entity.User;
import com.investmentchain.repository.UserRepository;
import com.investmentchain.service.web3.Web3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/wallet")
@CrossOrigin(origins = "*")
public class WalletController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Web3Service web3Service;

    @PostMapping("/connect")
    public ResponseEntity<?> connectWallet(@RequestBody WalletConnectionRequest request) {
        try {
            // Get the authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = authentication.getName();

            // Validate wallet address
            if (!web3Service.isValidAddress(request.getWalletAddress())) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Invalid Ethereum wallet address");
                return ResponseEntity.badRequest().body(error);
            }

            // Get user from database
            Optional<User> userOpt = userRepository.findByEmail(userEmail);
            if (userOpt.isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "User not found");
                return ResponseEntity.status(404).body(error);
            }

            User user = userOpt.get();
            
            // Check if wallet address is already connected to another user
            if (userRepository.existsByWalletAddress(request.getWalletAddress())) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Wallet address is already connected to another account");
                return ResponseEntity.badRequest().body(error);
            }

            // Connect wallet to user
            user.setWalletAddress(request.getWalletAddress());
            user.setIsVerified(true); // Mark as verified when wallet is connected
            userRepository.save(user);

            // Get wallet info
            Web3Service.WalletInfo walletInfo = web3Service.connectWallet(request.getWalletAddress());

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Wallet connected successfully");
            response.put("walletAddress", user.getWalletAddress());
            response.put("balance", walletInfo.getBalance());
            response.put("isVerified", user.getIsVerified());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/info")
    public ResponseEntity<?> getWalletInfo() {
        try {
            // Get the authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = authentication.getName();

            Optional<User> userOpt = userRepository.findByEmail(userEmail);
            if (userOpt.isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "User not found");
                return ResponseEntity.status(404).body(error);
            }

            User user = userOpt.get();
            
            if (user.getWalletAddress() == null || user.getWalletAddress().isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "No wallet connected");
                return ResponseEntity.badRequest().body(error);
            }

            // Get wallet info
            Web3Service.WalletInfo walletInfo = web3Service.connectWallet(user.getWalletAddress());

            Map<String, Object> response = new HashMap<>();
            response.put("walletAddress", user.getWalletAddress());
            response.put("balance", walletInfo.getBalance());
            response.put("isVerified", user.getIsVerified());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
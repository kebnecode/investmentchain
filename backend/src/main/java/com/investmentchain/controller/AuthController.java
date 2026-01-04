package com.investmentchain.controller;

import com.investmentchain.dto.AuthRequest;
import com.investmentchain.dto.AuthResponse;
import com.investmentchain.dto.RegisterRequest;
import com.investmentchain.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        var response = authenticationService.authenticate(request);
        
        if (response.isPresent()) {
            return ResponseEntity.ok(response.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid credentials");
            return ResponseEntity.status(401).body(error);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        var response = authenticationService.register(request);
        
        if (response.isPresent()) {
            return ResponseEntity.ok(response.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "User with this email already exists");
            return ResponseEntity.status(400).body(error);
        }
    }
}
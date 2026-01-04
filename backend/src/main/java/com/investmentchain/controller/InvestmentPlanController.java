package com.investmentchain.controller;

import com.investmentchain.entity.InvestmentPlan;
import com.investmentchain.service.InvestmentPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@CrossOrigin(origins = "*")
public class InvestmentPlanController {

    @Autowired
    private InvestmentPlanService investmentPlanService;

    @GetMapping
    public ResponseEntity<List<InvestmentPlan>> getAllActivePlans() {
        List<InvestmentPlan> plans = investmentPlanService.getAllActivePlans();
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/all")
    public ResponseEntity<List<InvestmentPlan>> getAllPlans() {
        List<InvestmentPlan> plans = investmentPlanService.getAllPlans();
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvestmentPlan> getPlanById(@PathVariable Long id) {
        return investmentPlanService.getPlanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<InvestmentPlan> createPlan(@RequestBody InvestmentPlan investmentPlan) {
        InvestmentPlan createdPlan = investmentPlanService.createPlan(investmentPlan);
        return ResponseEntity.ok(createdPlan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentPlan> updatePlan(@PathVariable Long id, @RequestBody InvestmentPlan investmentPlanDetails) {
        try {
            InvestmentPlan updatedPlan = investmentPlanService.updatePlan(id, investmentPlanDetails);
            return ResponseEntity.ok(updatedPlan);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long id) {
        try {
            investmentPlanService.deletePlan(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
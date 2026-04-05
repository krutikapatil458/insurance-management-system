package com.example.insurance.controller;

import com.example.insurance.entity.Policy;
import com.example.insurance.service.PolicyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    @Autowired
    private PolicyService service;

    @PostMapping
    public Policy create(@Valid @RequestBody Policy policy) {
        return service.create(policy);
    }
    public void deleteById(Long id) {
        PolicyController repository = new PolicyController();
        repository.deleteById(id);
    }

    @GetMapping
    public List<Policy> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String deletePolicy(@PathVariable Long id) {
        service.deleteById(id);   // ✅ FIX
        return "Policy deleted successfully";
    }
}
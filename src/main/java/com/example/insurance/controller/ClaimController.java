package com.example.insurance.controller;

import com.example.insurance.entity.Claim;
import com.example.insurance.service.ClaimService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService service;

    @PostMapping
    public Claim submit(@Valid @RequestBody Claim claim) {
        return service.submit(claim);
    }

    @PutMapping("/{id}/approve")
    public Claim approve(@PathVariable Long id) {
        return service.approve(id);
    }

    @PutMapping("/{id}/reject")
    public Claim reject(@PathVariable Long id) {
        return service.reject(id);
    }

    @GetMapping("/user/{userId}")
    public List<Claim> getUserClaims(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
}

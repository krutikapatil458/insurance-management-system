package com.example.insurance.service;

import com.example.insurance.entity.Claim;
import com.example.insurance.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository repo;

    public Claim submit(Claim claim) {
        claim.setStatus("PENDING");
        return repo.save(claim);
    }

    public Claim approve(Long id) {
        Claim claim = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("APPROVED");
        return repo.save(claim);
    }

    public Claim reject(Long id) {
        Claim claim = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("REJECTED");
        return repo.save(claim);
    }

    public List<Claim> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
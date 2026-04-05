package com.example.insurance.service;

import com.example.insurance.entity.Policy;
import com.example.insurance.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository repository;

    // ✅ CREATE POLICY
    public Policy create(Policy policy) {
        return repository.save(policy);
    }

    // ✅ GET ALL POLICIES
    public List<Policy> getAll() {
        return repository.findAll();
    }

    // ✅ GET POLICY BY ID
    public Policy getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
    }

    // ✅ UPDATE POLICY
    public Policy update(Long id, Policy newPolicy) {
        Policy existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        existing.setPolicyName(newPolicy.getPolicyName());
        existing.setDescription(newPolicy.getDescription());
        existing.setPremium(newPolicy.getPremium());

        return repository.save(existing);
    }

    // ✅ DELETE POLICY
    public void deleteById(Long id) {

            repository.deleteById(id);
        }

}
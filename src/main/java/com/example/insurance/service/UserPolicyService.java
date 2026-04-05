package com.example.insurance.service;

import com.example.insurance.entity.*;
import com.example.insurance.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserPolicyService {

    @Autowired
    private UserPolicyRepository userPolicyRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PolicyRepository policyRepository;

    // ✅ CREATE
    public UserPolicy create(UserPolicy userPolicy) {

        Long userId = userPolicy.getUser().getId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long policyId = userPolicy.getPolicy().getId();
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        userPolicy.setUser(user);
        userPolicy.setPolicy(policy);

        return userPolicyRepository.save(userPolicy);
    }

    // ✅ GET ALL
    public List<UserPolicy> getAll() {
        return userPolicyRepository.findAll();
    }

    // ✅ DELETE
    public void deleteById(Long id) {
        userPolicyRepository.deleteById(id);
    }
}
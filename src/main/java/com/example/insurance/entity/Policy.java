package com.example.insurance.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyName;
    private String description;
    private double premium;

    // ✅ Link with UserPolicy
    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL)
    private List<UserPolicy> userPolicies;
}
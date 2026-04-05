package com.example.insurance.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
public class UserPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"userPolicies"})
    private User user;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    @JsonIgnoreProperties({"userPolicies"})
    private Policy policy;

    // ✅ GET USER
    public User getUser() {
        return user;
    }

    // ✅ FIXED SET USER
    public void setUser(User user) {
        this.user = user;
    }

    // ✅ GET POLICY
    public Policy getPolicy() {
        return policy;
    }

    // ✅ SET POLICY
    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    // ✅ OPTIONAL (GOOD PRACTICE)

    public Long getId() {
        return id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
package com.example.insurance.repository;
import com.example.insurance.repository.UserPolicyRepository;
import com.example.insurance.entity.UserPolicy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPolicyRepository extends JpaRepository<UserPolicy, Long> {
}
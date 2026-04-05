package com.example.insurance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name required")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Password required")
    private String password;

    // ✅ Link with UserPolicy (NOT Policy directly)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserPolicy> userPolicies;
}
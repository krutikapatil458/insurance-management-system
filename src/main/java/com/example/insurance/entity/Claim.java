package com.example.insurance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private Long policyId;

    @NotBlank
    private String description;

    private String status = "PENDING";

    private LocalDate claimDate = LocalDate.now();
}
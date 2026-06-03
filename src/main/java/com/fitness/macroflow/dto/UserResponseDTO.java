package com.fitness.macroflow.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private String email;
    private String fullName;
    private String gender;
    private Double heightInCm;
    private Double weightInKg;
    private LocalDate birthDate;
    private Boolean isOnboardingCompleted;
    private LocalDateTime createdAt;
}

package com.fitness.macroflow.dto;

import java.time.LocalDate;

import com.fitness.macroflow.utils.GenderEnum;

import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserProfileRequestDTO {
    @Size(min = 3, max = 50)
    private String fullName;

    @Enumerated(EnumType.STRING)
    private GenderEnum gender;

    @Positive
    private Double heightInCm;

    @Positive
    private Double weightInKg;

    @Past
    private LocalDate birthDate;
}

package com.fitness.macroflow.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WeightLogRequestDTO {

    @NotNull(message = "Weight is required")
    @Positive(message = "Weight cannot be negative")
    private Double weightInKg;

    @NotNull(message = "Log date and time is required")
    @PastOrPresent(message = "Log date cannot be in the future")
    private LocalDateTime loggedAt;
}

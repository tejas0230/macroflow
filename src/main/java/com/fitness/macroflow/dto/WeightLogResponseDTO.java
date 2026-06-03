package com.fitness.macroflow.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WeightLogResponseDTO {
    private UUID id;
    private Double weightInKg;
    private LocalDateTime loggedAt;
}

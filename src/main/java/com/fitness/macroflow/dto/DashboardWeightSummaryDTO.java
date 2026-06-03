package com.fitness.macroflow.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardWeightSummaryDTO {

    private Double currentWeightKg;
    private Double previousWeightKg;
    private Double weightChangeKg;
    private LocalDateTime latestLoggedAt;
}

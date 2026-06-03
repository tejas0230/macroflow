package com.fitness.macroflow.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDataDTO {

    private LocalDate date;
    private DashboardMacroSummaryDTO todaySummary;
    private DashboardNutritionGoalsDTO nutritionGoals;
    private DashboardWeightSummaryDTO weight;
    private List<DashboardMealSummaryDTO> todaysMeals;
}

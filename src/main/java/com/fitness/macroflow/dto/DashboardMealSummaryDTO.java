package com.fitness.macroflow.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fitness.macroflow.utils.MealTypeEnum;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardMealSummaryDTO {

    private UUID id;
    private MealTypeEnum mealType;
    private LocalDateTime mealTime;
    private Double totalCalories;
    private Double totalProtein;
    private Double totalCarbohydrates;
    private Double totalFat;
    private Double totalFiber;
}

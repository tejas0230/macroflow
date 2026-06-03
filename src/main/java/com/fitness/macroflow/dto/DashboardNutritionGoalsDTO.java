package com.fitness.macroflow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardNutritionGoalsDTO {

    private Integer targetCalories;
    private Integer targetProtein;
    private Integer targetCarbohydrates;
    private Integer targetFat;
    private Integer targetFiber;
    private Integer targetWater;
    private Double targetWeight;
}

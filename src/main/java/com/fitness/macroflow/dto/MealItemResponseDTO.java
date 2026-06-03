package com.fitness.macroflow.dto;

import java.util.UUID;

import com.fitness.macroflow.utils.ServingSizeUnitEnum;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MealItemResponseDTO {
    private UUID id;
    private String foodItemName;
    private String foodItemImageUrl;
    private Double quantity;
    private ServingSizeUnitEnum servingSizeUnit;
    private Double calculatedCalories;
    private Double calculatedProtein;
    private Double calculatedCarbohydrates;
    private Double calculatedFat;
    private Double calculatedFiber;
    private Double calculatedSugar;
}

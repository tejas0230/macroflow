package com.fitness.macroflow.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fitness.macroflow.utils.FoodItemTypeEnum;
import com.fitness.macroflow.utils.ServingSizeUnitEnum;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemLibraryResponseDTO {

    private UUID id;
    private String name;
    private String imageUrl;
    private String brand;
    private Double servingSizeQuantity;
    private ServingSizeUnitEnum servingSizeUnit;
    private Double servingWeightGrams;
    private Double caloriesPer100g;
    private Double proteinPer100g;
    private Double carbohydratesPer100g;
    private Double fatPer100g;
    private Double fiberPer100g;
    private Double sugarPer100g;
    private Boolean isVerified;
    private FoodItemTypeEnum foodItemType;
    private LocalDateTime createdAt;
}

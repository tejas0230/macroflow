package com.fitness.macroflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import org.hibernate.validator.constraints.URL;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

import com.fitness.macroflow.utils.FoodItemTypeEnum;
import com.fitness.macroflow.utils.ServingSizeUnitEnum;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemLibraryRequestDTO {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 100)
    private String name;

    @URL
    private String imageUrl;

    private String brand;

    @Positive
    @NotNull(message = "Serving size quantity is required")
    private Double servingSizeQuantity;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Serving size unit is required")
    private ServingSizeUnitEnum servingSizeUnit;

    @Positive
    @NotNull(message = "Serving weight grams is required")
    private Double servingWeightGrams;

    @PositiveOrZero
    @NotNull(message = "Calories per 100g is required")
    private Double caloriesPer100g;

    @PositiveOrZero
    @NotNull(message = "Protein per 100g is required")
    private Double proteinPer100g;

    @PositiveOrZero
    @NotNull(message = "Carbohydrates per 100g is required")
    private Double carbohydratesPer100g;

    @PositiveOrZero
    @NotNull(message = "Fat per 100g is required")
    private Double fatPer100g;

    @PositiveOrZero
    @NotNull(message = "Fiber per 100g is required")
    private Double fiberPer100g;

    @PositiveOrZero
    @NotNull(message = "Sugar per 100g is required")
    private Double sugarPer100g;

    @NotNull(message = "Food item type is required")
    @Enumerated(EnumType.STRING)
    private FoodItemTypeEnum foodItemType;
}

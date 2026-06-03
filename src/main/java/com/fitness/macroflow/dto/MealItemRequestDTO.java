package com.fitness.macroflow.dto;

import java.util.UUID;

import com.fitness.macroflow.utils.ServingSizeUnitEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MealItemRequestDTO {
    @NotBlank(message = "Food item id is required")
    private UUID foodItemId;

    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be greater than 0")
    private Double quantity;

    @NotNull(message = "Serving size unit is required")
    @Enumerated(EnumType.STRING)
    private ServingSizeUnitEnum servingSizeUnit;
}

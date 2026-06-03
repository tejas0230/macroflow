package com.fitness.macroflow.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fitness.macroflow.utils.MealTypeEnum;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MealRequestDTO {
    @NotNull(message = "Meal type is required")
    @Enumerated(EnumType.STRING)
    private MealTypeEnum mealType;
    
    @NotNull(message = "Meal time is required")
    private LocalDateTime mealTime;

    private String notes;

    @NotEmpty(message = "Meal items are required")
    private List<MealItemRequestDTO> mealItems;
}

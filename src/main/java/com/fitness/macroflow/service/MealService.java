package com.fitness.macroflow.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.fitness.macroflow.dto.MealRequestDTO;
import com.fitness.macroflow.dto.MealResponseDTO;

public interface MealService {
    MealResponseDTO createMeal(MealRequestDTO mealRequestDTO);
    List<MealResponseDTO> getMealsByDate(LocalDate date);
    MealResponseDTO getMealById(UUID mealId);
}

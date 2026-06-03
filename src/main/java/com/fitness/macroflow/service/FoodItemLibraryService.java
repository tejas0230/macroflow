package com.fitness.macroflow.service;

import org.springframework.data.domain.Page;
import java.util.UUID;

import com.fitness.macroflow.dto.FoodItemLibraryRequestDTO;
import com.fitness.macroflow.dto.FoodItemLibraryResponseDTO;

public interface FoodItemLibraryService {

    Page<FoodItemLibraryResponseDTO> getAllFoodItems(String search, int page, int size);
    FoodItemLibraryResponseDTO getFoodItemById(UUID id);
    FoodItemLibraryResponseDTO createFoodItem(FoodItemLibraryRequestDTO foodItemLibraryRequestDTO);
    
}

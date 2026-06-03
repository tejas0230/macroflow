package com.fitness.macroflow.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.fitness.macroflow.dto.FoodItemLibraryRequestDTO;
import com.fitness.macroflow.dto.FoodItemLibraryResponseDTO;
import com.fitness.macroflow.entity.FoodItemsLibraryEntity;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.exceptions.ResourceNotFoundExcepection;
import com.fitness.macroflow.repository.FoodItemLibraryRepository;
import com.fitness.macroflow.repository.UserRepository;

@Service
public class FoodItemLibraryServiceImpl implements FoodItemLibraryService{

    private final FoodItemLibraryRepository foodItemLibraryRepository;

    private final UserRepository userRepository;

    public FoodItemLibraryServiceImpl(FoodItemLibraryRepository foodItemLibraryRepository, UserRepository userRepository) {
        this.foodItemLibraryRepository = foodItemLibraryRepository;
        this.userRepository = userRepository;
    }

    private UserEntity getAuthenticatedUser() {
        UUID userId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundExcepection("User not found"));
    }

    @Override
    public Page<FoodItemLibraryResponseDTO> getAllFoodItems(String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<FoodItemsLibraryEntity> foodItemsLibraryEntities ;

        if(search==null || search.isBlank()) {
            foodItemsLibraryEntities = foodItemLibraryRepository.findAll(pageable);
        } else {
            foodItemsLibraryEntities = foodItemLibraryRepository.findByNameContainingIgnoreCase(search, pageable);
        }
        return foodItemsLibraryEntities.map(this::toResponseDTO);
    }

    private FoodItemLibraryResponseDTO toResponseDTO(FoodItemsLibraryEntity entity) {
        FoodItemLibraryResponseDTO dto = new FoodItemLibraryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setImageUrl(entity.getImageUrl());
        dto.setBrand(entity.getBrand());
        dto.setServingSizeQuantity(entity.getServingSizeQuantity());
        dto.setServingSizeUnit(entity.getServingSizeUnit());
        dto.setServingWeightGrams(entity.getServingWeightGrams());
        dto.setCaloriesPer100g(entity.getCaloriesPer100g());
        dto.setProteinPer100g(entity.getProteinPer100g());
        dto.setCarbohydratesPer100g(entity.getCarbohydratesPer100g());
        dto.setFatPer100g(entity.getFatPer100g());
        dto.setFiberPer100g(entity.getFiberPer100g());
        dto.setSugarPer100g(entity.getSugarPer100g());
        dto.setIsVerified(entity.getIsVerified());
        dto.setFoodItemType(entity.getFoodItemType());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }

    @Override
    public FoodItemLibraryResponseDTO getFoodItemById(UUID id) {

        FoodItemsLibraryEntity foodItemsLibraryEntity = foodItemLibraryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExcepection("Food item not found"));

        return toResponseDTO(foodItemsLibraryEntity);
    }

    @Override
    public FoodItemLibraryResponseDTO createFoodItem(FoodItemLibraryRequestDTO foodItemLibraryRequestDTO) {
        FoodItemsLibraryEntity foodItemsLibraryEntity = new FoodItemsLibraryEntity();
        foodItemsLibraryEntity.setName(foodItemLibraryRequestDTO.getName());
        foodItemsLibraryEntity.setImageUrl(foodItemLibraryRequestDTO.getImageUrl());
        foodItemsLibraryEntity.setBrand(foodItemLibraryRequestDTO.getBrand());
        foodItemsLibraryEntity.setServingSizeQuantity(foodItemLibraryRequestDTO.getServingSizeQuantity());
        foodItemsLibraryEntity.setServingSizeUnit(foodItemLibraryRequestDTO.getServingSizeUnit());
        foodItemsLibraryEntity.setServingWeightGrams(foodItemLibraryRequestDTO.getServingWeightGrams());
        foodItemsLibraryEntity.setCaloriesPer100g(foodItemLibraryRequestDTO.getCaloriesPer100g());
        foodItemsLibraryEntity.setProteinPer100g(foodItemLibraryRequestDTO.getProteinPer100g());
        foodItemsLibraryEntity.setCarbohydratesPer100g(foodItemLibraryRequestDTO.getCarbohydratesPer100g());
        foodItemsLibraryEntity.setFatPer100g(foodItemLibraryRequestDTO.getFatPer100g());
        foodItemsLibraryEntity.setFiberPer100g(foodItemLibraryRequestDTO.getFiberPer100g());
        foodItemsLibraryEntity.setSugarPer100g(foodItemLibraryRequestDTO.getSugarPer100g());
        foodItemsLibraryEntity.setIsVerified(false);
        foodItemsLibraryEntity.setFoodItemType(foodItemLibraryRequestDTO.getFoodItemType());
        foodItemsLibraryEntity.setCreatedAt(LocalDateTime.now());
        foodItemsLibraryEntity.setUpdatedAt(LocalDateTime.now());
        foodItemsLibraryEntity.setCreatedByUser(getAuthenticatedUser());
        foodItemsLibraryEntity = foodItemLibraryRepository.save(foodItemsLibraryEntity);
        return toResponseDTO(foodItemsLibraryEntity);
    }
}

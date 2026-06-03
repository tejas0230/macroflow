package com.fitness.macroflow.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fitness.macroflow.dto.MealItemRequestDTO;
import com.fitness.macroflow.dto.MealItemResponseDTO;
import com.fitness.macroflow.dto.MealRequestDTO;
import com.fitness.macroflow.dto.MealResponseDTO;
import com.fitness.macroflow.entity.FoodItemsLibraryEntity;
import com.fitness.macroflow.entity.MealEntity;
import com.fitness.macroflow.entity.MealItemsEntity;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.exceptions.ResourceNotFoundExcepection;
import com.fitness.macroflow.repository.FoodItemLibraryRepository;
import com.fitness.macroflow.repository.MealRepository;
import com.fitness.macroflow.utils.AuthenticatedUser;
import com.fitness.macroflow.utils.ServingSizeUnitEnum;

@Service
public class MealServiceImpl implements MealService {

    private final MealRepository mealRepository;
    private final AuthenticatedUser authenticatedUser;
    private final FoodItemLibraryRepository foodItemLibraryRepository;

    public MealServiceImpl(MealRepository mealRepository, AuthenticatedUser authenticatedUser, FoodItemLibraryRepository foodItemLibraryRepository
    ) {
        this.mealRepository = mealRepository;
        this.authenticatedUser = authenticatedUser;
        this.foodItemLibraryRepository = foodItemLibraryRepository;
    }

    @Override
    @Transactional
    public MealResponseDTO createMeal(MealRequestDTO mealRequestDTO) {
        MealEntity meal = new MealEntity();
        meal.setMealType(mealRequestDTO.getMealType());
        meal.setMealTime(mealRequestDTO.getMealTime());
        meal.setNotes(mealRequestDTO.getNotes());
        meal.setUser(authenticatedUser.getAuthenticatedUser());
        meal.setCreatedAt(LocalDateTime.now());
        meal.setUpdatedAt(LocalDateTime.now());
        meal.setMealItems(new ArrayList<>());

        Double totalCalories = 0.0;
        Double totalProtein  = 0.0;
        Double totalCarbs    = 0.0;
        Double totalFats     = 0.0;
        Double totalFiber    = 0.0;
        Double totalSugar    = 0.0;

        for (MealItemRequestDTO mealItem : mealRequestDTO.getMealItems()) {
            FoodItemsLibraryEntity foodItem = foodItemLibraryRepository.findById(mealItem.getFoodItemId()).orElseThrow(() -> new ResourceNotFoundExcepection("Food Item not found"));

            Double gramsConsumed;
            Double factor;
            if (mealItem.getServingSizeUnit() == ServingSizeUnitEnum.GRAM || mealItem.getServingSizeUnit() == ServingSizeUnitEnum.ML) {
                gramsConsumed = mealItem.getQuantity();
                factor = gramsConsumed / 100;
            } else {
                gramsConsumed = foodItem.getServingWeightGrams() * mealItem.getQuantity();
                factor = gramsConsumed / foodItem.getServingWeightGrams();
            }

            Double calculatedCalories = factor * foodItem.getCaloriesPer100g();
            Double calculatedCarbs    = factor * foodItem.getCarbohydratesPer100g();
            Double calculatedProtein  = factor * foodItem.getProteinPer100g();
            Double calculatedFats     = factor * foodItem.getFatPer100g();
            Double calculatedFiber    = factor * foodItem.getFiberPer100g();
            Double calculatedSugar    = factor * foodItem.getSugarPer100g();

            totalCalories += calculatedCalories;
            totalCarbs    += calculatedCarbs;
            totalProtein  += calculatedProtein;
            totalFats     += calculatedFats;
            totalFiber    += calculatedFiber;
            totalSugar    += calculatedSugar;

            MealItemsEntity newMealItem = new MealItemsEntity();
            newMealItem.setFoodItem(foodItem);
            newMealItem.setMeal(meal);
            newMealItem.setQuantity(mealItem.getQuantity());
            newMealItem.setServingSizeUnit(mealItem.getServingSizeUnit());
            newMealItem.setCalculatedCalories(calculatedCalories);
            newMealItem.setCalculatedCarbohydrates(calculatedCarbs);
            newMealItem.setCalculatedFat(calculatedFats);
            newMealItem.setCalculatedFiber(calculatedFiber);
            newMealItem.setCalculatedProtein(calculatedProtein);
            newMealItem.setCalculatedSugar(calculatedSugar);
            newMealItem.setCreatedAt(LocalDateTime.now());
            newMealItem.setUpdatedAt(LocalDateTime.now());

            meal.getMealItems().add(newMealItem);
        }

        meal.setTotalCalories(totalCalories);
        meal.setTotalCarbohydrates(totalCarbs);
        meal.setTotalFat(totalFats);
        meal.setTotalProtein(totalProtein);
        meal.setTotalFiber(totalFiber);

        mealRepository.save(meal);
        return toResponseDTO(meal);
    }

    @Override
    public List<MealResponseDTO> getMealsByDate(LocalDate date)
    {
        UserEntity user = authenticatedUser.getAuthenticatedUser();
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay   = date.atTime(LocalTime.MAX);

        List<MealEntity> meals = new ArrayList<>();
        meals = mealRepository.findByUserIdAndMealTimeBetween(user.getId(),startOfDay,endOfDay);
        return meals.stream().map(this::toResponseDTO).toList();
    }

    @Override 
    public MealResponseDTO getMealById(UUID mealId)
    {
        UserEntity user = authenticatedUser.getAuthenticatedUser();
        MealEntity meal = mealRepository.findByIdAndUserId(mealId, user.getId()).orElseThrow(() -> new ResourceNotFoundExcepection("Meal not found"));
        return toResponseDTO(meal);
    }


    private MealResponseDTO toResponseDTO(MealEntity meal) {
        MealResponseDTO mealResponse = new MealResponseDTO();
        mealResponse.setId(meal.getId());
        mealResponse.setMealType(meal.getMealType());
        mealResponse.setMealTime(meal.getMealTime());
        mealResponse.setNotes(meal.getNotes());
        mealResponse.setAiFeedback(meal.getAiFeedback());
        mealResponse.setTotalCalories(meal.getTotalCalories());
        mealResponse.setTotalProtein(meal.getTotalProtein());
        mealResponse.setTotalCarbohydrates(meal.getTotalCarbohydrates());
        mealResponse.setTotalFat(meal.getTotalFat());
        mealResponse.setTotalFiber(meal.getTotalFiber());
        mealResponse.setCreatedAt(meal.getCreatedAt());
        mealResponse.setMealItems(meal.getMealItems().stream().map(item -> {
            MealItemResponseDTO itemResponse = new MealItemResponseDTO();
            itemResponse.setId(item.getId());
            itemResponse.setFoodItemName(item.getFoodItem().getName());
            itemResponse.setFoodItemImageUrl(item.getFoodItem().getImageUrl());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setServingSizeUnit(item.getServingSizeUnit());
            itemResponse.setCalculatedCalories(item.getCalculatedCalories());
            itemResponse.setCalculatedProtein(item.getCalculatedProtein());
            itemResponse.setCalculatedCarbohydrates(item.getCalculatedCarbohydrates());
            itemResponse.setCalculatedFat(item.getCalculatedFat());
            itemResponse.setCalculatedFiber(item.getCalculatedFiber());
            itemResponse.setCalculatedSugar(item.getCalculatedSugar());
            return itemResponse;
        }).toList());
        return mealResponse;
    }

}

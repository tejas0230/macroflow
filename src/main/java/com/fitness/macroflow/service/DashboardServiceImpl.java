package com.fitness.macroflow.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.fitness.macroflow.dto.DashboardDataDTO;
import com.fitness.macroflow.dto.DashboardMacroSummaryDTO;
import com.fitness.macroflow.dto.DashboardMealSummaryDTO;
import com.fitness.macroflow.dto.DashboardNutritionGoalsDTO;
import com.fitness.macroflow.dto.DashboardWeightSummaryDTO;
import com.fitness.macroflow.entity.MealEntity;
import com.fitness.macroflow.entity.NutritionGoalsEntity;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.entity.WeightLogEntity;
import com.fitness.macroflow.repository.MealRepository;
import com.fitness.macroflow.repository.NutritionGoalsRepository;
import com.fitness.macroflow.repository.WeightLogRepository;
import com.fitness.macroflow.utils.AuthenticatedUser;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final AuthenticatedUser authenticatedUser;
    private final MealRepository mealRepository;
    private final WeightLogRepository weightLogRepository;
    private final NutritionGoalsRepository nutritionGoalsRepository;

    public DashboardServiceImpl(
            AuthenticatedUser authenticatedUser,
            MealRepository mealRepository,
            WeightLogRepository weightLogRepository,
            NutritionGoalsRepository nutritionGoalsRepository)
    {
        this.authenticatedUser = authenticatedUser;
        this.mealRepository = mealRepository;
        this.weightLogRepository = weightLogRepository;
        this.nutritionGoalsRepository = nutritionGoalsRepository;
    }

    @Override
    public DashboardDataDTO getDashboardData()
    {
        UserEntity user = authenticatedUser.getAuthenticatedUser();
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        List<MealEntity> todaysMeals = mealRepository.findByUserIdAndMealTimeBetween(
                user.getId(), startOfDay, endOfDay);

        DashboardMacroSummaryDTO todaySummary = buildMacroSummary(todaysMeals);
        DashboardNutritionGoalsDTO nutritionGoals = buildNutritionGoals(user.getId());
        DashboardWeightSummaryDTO weight = buildWeightSummary(user);
        List<DashboardMealSummaryDTO> mealSummaries = todaysMeals.stream()
                .map(this::toMealSummary)
                .toList();

        DashboardDataDTO dashboard = new DashboardDataDTO();
        dashboard.setDate(today);
        dashboard.setTodaySummary(todaySummary);
        dashboard.setNutritionGoals(nutritionGoals);
        dashboard.setWeight(weight);
        dashboard.setTodaysMeals(mealSummaries);
        return dashboard;
    }

    private DashboardMacroSummaryDTO buildMacroSummary(List<MealEntity> meals)
    {
        DashboardMacroSummaryDTO summary = new DashboardMacroSummaryDTO();
        summary.setMealCount(meals.size());
        summary.setTotalCalories(sum(meals, MealEntity::getTotalCalories));
        summary.setTotalProtein(sum(meals, MealEntity::getTotalProtein));
        summary.setTotalCarbohydrates(sum(meals, MealEntity::getTotalCarbohydrates));
        summary.setTotalFat(sum(meals, MealEntity::getTotalFat));
        summary.setTotalFiber(sum(meals, MealEntity::getTotalFiber));
        return summary;
    }

    private DashboardNutritionGoalsDTO buildNutritionGoals(java.util.UUID userId)
    {
        return nutritionGoalsRepository.findTopByUser_IdOrderByUpdatedAtDesc(userId)
                .map(this::toNutritionGoals)
                .orElse(null);
    }

    private DashboardWeightSummaryDTO buildWeightSummary(UserEntity user)
    {
        List<WeightLogEntity> recentLogs = weightLogRepository
                .findByUserOrderByLoggedAtDesc(user, PageRequest.of(0, 2));

        DashboardWeightSummaryDTO weight = new DashboardWeightSummaryDTO();

        if (recentLogs.isEmpty()) {
            weight.setCurrentWeightKg(user.getWeightInKg());
            return weight;
        }

        WeightLogEntity latest = recentLogs.get(0);
        weight.setCurrentWeightKg(latest.getWeightInKg());
        weight.setLatestLoggedAt(latest.getLoggedAt());

        if (recentLogs.size() > 1) {
            WeightLogEntity previous = recentLogs.get(1);
            weight.setPreviousWeightKg(previous.getWeightInKg());
            weight.setWeightChangeKg(latest.getWeightInKg() - previous.getWeightInKg());
        }

        return weight;
    }

    private DashboardMealSummaryDTO toMealSummary(MealEntity meal)
    {
        DashboardMealSummaryDTO summary = new DashboardMealSummaryDTO();
        summary.setId(meal.getId());
        summary.setMealType(meal.getMealType());
        summary.setMealTime(meal.getMealTime());
        summary.setTotalCalories(meal.getTotalCalories());
        summary.setTotalProtein(meal.getTotalProtein());
        summary.setTotalCarbohydrates(meal.getTotalCarbohydrates());
        summary.setTotalFat(meal.getTotalFat());
        summary.setTotalFiber(meal.getTotalFiber());
        return summary;
    }

    private DashboardNutritionGoalsDTO toNutritionGoals(NutritionGoalsEntity goals)
    {
        DashboardNutritionGoalsDTO dto = new DashboardNutritionGoalsDTO();
        dto.setTargetCalories(goals.getTargetCalories());
        dto.setTargetProtein(goals.getTargetProtein());
        dto.setTargetCarbohydrates(goals.getTargetCarbohydrates());
        dto.setTargetFat(goals.getTargetFat());
        dto.setTargetFiber(goals.getTargetFiber());
        dto.setTargetWater(goals.getTargetWater());
        dto.setTargetWeight(goals.getTargetWeight());
        return dto;
    }

    private double sum(List<MealEntity> meals, java.util.function.ToDoubleFunction<MealEntity> extractor)
    {
        return meals.stream().mapToDouble(extractor).sum();
    }
}

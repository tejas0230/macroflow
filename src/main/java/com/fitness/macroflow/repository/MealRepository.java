package com.fitness.macroflow.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitness.macroflow.entity.MealEntity;

public interface MealRepository extends JpaRepository<MealEntity, UUID> {
    List<MealEntity> findByUserIdAndMealTimeBetween(UUID id, LocalDateTime start, LocalDateTime end);
    Optional<MealEntity> findByIdAndUserId(UUID mealId, UUID userId);
}

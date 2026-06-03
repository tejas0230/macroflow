package com.fitness.macroflow.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitness.macroflow.entity.NutritionGoalsEntity;

public interface NutritionGoalsRepository extends JpaRepository<NutritionGoalsEntity, UUID> {

    Optional<NutritionGoalsEntity> findTopByUser_IdOrderByUpdatedAtDesc(UUID userId);
}

package com.fitness.macroflow.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.entity.WeightLogEntity;

public interface WeightLogRepository extends JpaRepository<WeightLogEntity,UUID> {

    List<WeightLogEntity> findByUserOrderByLoggedAtDesc(UserEntity user, Pageable pageable);

}

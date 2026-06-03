package com.fitness.macroflow.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fitness.macroflow.utils.MuscleGroupEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "exercise_library")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ExerciseLibraryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "image_url", nullable = true)
    private String imageUrl;

    @Column(name = "primary_muscle_group", nullable = true)
    @Enumerated(EnumType.STRING)
    private MuscleGroupEnum primaryMuscleGroup;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

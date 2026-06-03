package com.fitness.macroflow.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.fitness.macroflow.utils.MealTypeEnum;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "meals")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MealEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "meal_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private MealTypeEnum mealType;
    
    @Column(name = "meal_time", nullable = false)
    private LocalDateTime mealTime;

    @Column(name = "notes", nullable = true)
    private String notes;

    @Column(name = "ai_feedback", nullable = true)
    private String aiFeedback;

    @Column(name = "total_calories", nullable = false)
    private Double totalCalories;

    @Column(name = "total_protein", nullable = false)
    private Double totalProtein;

    @Column(name = "total_carbohydrates", nullable = false)
    private Double totalCarbohydrates;
    
    @Column(name = "total_fat", nullable = false)
    private Double totalFat;

    @Column(name = "total_fiber", nullable = false)
    private Double totalFiber;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id" , nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "meal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealItemsEntity> mealItems;
}

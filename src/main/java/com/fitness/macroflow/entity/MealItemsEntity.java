package com.fitness.macroflow.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fitness.macroflow.utils.ServingSizeUnitEnum;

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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "meal_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MealItemsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "meal_id" , nullable = false)
    private MealEntity meal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_item_id" , nullable = false)
    private FoodItemsLibraryEntity foodItem;

    @Column(name = "quantity", nullable = false)
    private Double quantity;

    @Column(name = "serving_size_unit", nullable = false)
    @Enumerated(EnumType.STRING)
    private ServingSizeUnitEnum servingSizeUnit;
    
    @Column(name ="calculated_calories", nullable = false)
    private Double calculatedCalories;

    @Column(name ="calculated_protein", nullable = false)
    private Double calculatedProtein;

    @Column(name ="calculated_carbohydrates", nullable = false)
    private Double calculatedCarbohydrates;

    @Column(name ="calculated_fat", nullable = false)
    private Double calculatedFat;

    @Column(name ="calculated_fiber", nullable = false)
    private Double calculatedFiber;

    @Column(name ="calculated_sugar", nullable = false)
    private Double calculatedSugar;

    @Column(name ="created_at")
    private LocalDateTime createdAt;

    @Column(name ="updated_at")
    private LocalDateTime updatedAt;
}

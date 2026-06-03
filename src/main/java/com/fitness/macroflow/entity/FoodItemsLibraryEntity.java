package com.fitness.macroflow.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fitness.macroflow.utils.FoodItemTypeEnum;
import com.fitness.macroflow.utils.ServingSizeUnitEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.EnumType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "food_items_library")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FoodItemsLibraryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "image_url", nullable = true)
    private String imageUrl;    

    @Column(name = "brand", nullable = true)
    private String brand;

    @Column(name = "serving_size_quantity", nullable = false)
    private Double servingSizeQuantity;

    @Column(name = "serving_size_unit", nullable = false)
    @Enumerated(EnumType.STRING)
    private ServingSizeUnitEnum servingSizeUnit;

    @Column(name = "serving_weight_grams", nullable = false)
    private Double servingWeightGrams;

    @Column(name = "calories_per_100g", nullable = false)
    private Double caloriesPer100g;

    @Column(name = "protein_per_100g", nullable = false)
    private Double proteinPer100g;

    @Column(name = "carbohydrates_per_100g", nullable = false)
    private Double carbohydratesPer100g;

    @Column(name = "fat_per_100g", nullable = false)
    private Double fatPer100g;

    @Column(name = "fiber_per_100g", nullable = false)
    private Double fiberPer100g;

    @Column(name = "sugar_per_100g", nullable = false)
    private Double sugarPer100g;

    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified;

    @Column(name = "food_item_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private FoodItemTypeEnum foodItemType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id" , nullable = false)
    private UserEntity createdByUser;

}

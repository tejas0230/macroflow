package com.fitness.macroflow.repository;

import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fitness.macroflow.entity.FoodItemsLibraryEntity;

public interface FoodItemLibraryRepository extends JpaRepository<FoodItemsLibraryEntity, UUID> {
    Page<FoodItemsLibraryEntity> findAll(Pageable pageable);
    Page<FoodItemsLibraryEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @Query(value = """
            SELECT * FROM food_items_library
            WHERE similarity(name, :query) > 0.2
            ORDER BY similarity(name, :query) DESC
            LIMIT 1
            """, nativeQuery = true)
    FoodItemsLibraryEntity findBestMatchByTrigram(@Param("query") String query);
}

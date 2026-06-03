package com.fitness.macroflow.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.macroflow.dto.FoodItemLibraryRequestDTO;
import com.fitness.macroflow.dto.FoodItemLibraryResponseDTO;
import com.fitness.macroflow.service.FoodItemLibraryService;

import jakarta.validation.Valid;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/v1/foods")
public class FoodItemLibraryController {

    private final FoodItemLibraryService foodItemLibraryService;

    public FoodItemLibraryController(FoodItemLibraryService foodItemLibraryService) {
        this.foodItemLibraryService = foodItemLibraryService;
    }

    @GetMapping
    public ResponseEntity<Page<FoodItemLibraryResponseDTO>> getAllFoodItems(
        @RequestParam(required = false) String search,
        @RequestParam(required = false,defaultValue = "0") int page,
        @RequestParam(required = false,defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(foodItemLibraryService.getAllFoodItems(search, page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItemLibraryResponseDTO> getFoodItemById(@PathVariable UUID id) {
        return ResponseEntity.ok(foodItemLibraryService.getFoodItemById(id));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<FoodItemLibraryResponseDTO> createFoodItem(@Valid @RequestBody FoodItemLibraryRequestDTO foodItemLibraryRequestDTO) {
        return ResponseEntity.ok(foodItemLibraryService.createFoodItem(foodItemLibraryRequestDTO));
    }

}

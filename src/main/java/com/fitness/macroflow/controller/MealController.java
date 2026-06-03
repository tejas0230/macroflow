package com.fitness.macroflow.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.macroflow.dto.MealRequestDTO;
import com.fitness.macroflow.dto.MealResponseDTO;
import com.fitness.macroflow.service.MealService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/meals")
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @PostMapping
    public ResponseEntity<MealResponseDTO> createMeal(@Valid @RequestBody MealRequestDTO mealRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mealService.createMeal(mealRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<MealResponseDTO>> getMealsByDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(mealService.getMealsByDate(date));
    }

    @GetMapping("/{mealId}")
    public ResponseEntity<MealResponseDTO> getMealById(@PathVariable UUID mealId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(mealService.getMealById(mealId));
    }
    
}

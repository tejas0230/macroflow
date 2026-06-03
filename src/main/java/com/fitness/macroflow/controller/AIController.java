package com.fitness.macroflow.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fitness.macroflow.dto.FoodItemAIParseDTO;
import com.fitness.macroflow.dto.ParsedMealResponseDTO;
import com.fitness.macroflow.service.AIService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService)
    {
        this.aiService = aiService;
    }
    
    @PostMapping(value = "/parse-food-item",
    consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FoodItemAIParseDTO> parseMeal(@RequestParam("image") MultipartFile image) throws IOException
    {
        return ResponseEntity.status(HttpStatus.OK).body(aiService.parseMeal(image));
    }

    @PostMapping("/create-meal-from-nlp")
    public ResponseEntity<List<ParsedMealResponseDTO>> createMealFromNLP(@RequestBody String query) throws IOException
    {
        return ResponseEntity.status(HttpStatus.OK).body(aiService.createMealFromNLP(query));
    }
}

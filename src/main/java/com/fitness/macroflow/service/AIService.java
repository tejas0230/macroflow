package com.fitness.macroflow.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fitness.macroflow.dto.FoodItemAIParseDTO;
import com.fitness.macroflow.dto.ParsedMealResponseDTO;

public interface AIService {

    FoodItemAIParseDTO parseMeal(MultipartFile image) throws IOException;
    List<ParsedMealResponseDTO> createMealFromNLP(String query) throws IOException;
}

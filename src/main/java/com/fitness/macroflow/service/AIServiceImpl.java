package com.fitness.macroflow.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fitness.macroflow.dto.FoodItemAIParseDTO;
import com.fitness.macroflow.dto.FoodItemLibraryResponseDTO;
import com.fitness.macroflow.dto.ParsedMealResponseDTO;
import com.fitness.macroflow.entity.FoodItemsLibraryEntity;
import com.fitness.macroflow.repository.FoodItemLibraryRepository;

@Service
public class AIServiceImpl implements AIService {

    private final RestClient openAiRestClient;
    private final ObjectMapper objectMapper;
    private final FoodItemLibraryRepository foodItemLibraryRepository;

    @Value("${openai.model}")
    private String model;

    public AIServiceImpl(RestClient openAiRestClient, ObjectMapper objectMapper, FoodItemLibraryRepository foodItemLibraryRepository)
    {
        this.openAiRestClient = openAiRestClient;
        this.objectMapper = objectMapper;
        this.foodItemLibraryRepository = foodItemLibraryRepository;
    }

    @Override
    public FoodItemAIParseDTO parseMeal(MultipartFile image) throws IOException
    {
        String base64Image = Base64.getEncoder().encodeToString(image.getBytes());
        String mimeType = image.getContentType();
        String dataUrl = "data:" + mimeType + ";base64," + base64Image;

        String prompt = """
                Extract the nutrition label information from this image.
                Return JSON with exactly these fields:
                foodName, servingSizeQuantity, servingSizeUnit,
                calories, protein, carbohydrates, fat, fiber, sugar.
                If any field is missing, return null for that field.
                Return structured JSON only, no extra text.
                """;

        Map<String, Object> requestBody = Map.of(
            "model", model,
            "response_format", Map.of("type", "json_object"),
            "messages", List.of(
                Map.of(
                    "role", "user",
                    "content", List.of(
                        Map.of("type", "text", "text", prompt),
                        Map.of("type", "image_url",
                               "image_url", Map.of("url", dataUrl))
                    )
                )
            )
        );

        String rawResponse = openAiRestClient.post()
                .uri("/chat/completions")
                .body(requestBody)
                .retrieve()
                .body(String.class);

        JsonNode root = objectMapper.readTree(rawResponse);
        String content = root.path("choices").get(0).path("message").path("content").asText();

        return objectMapper.readValue(content, FoodItemAIParseDTO.class);
    }

    @Override
    public List<ParsedMealResponseDTO> createMealFromNLP(String query) throws IOException
    {
        String prompt = """
                Extract food items from the meal text.

                    Return ONLY valid JSON:

                    {
                    "items": [
                        {
                        "foodName": "",
                        "quantity": 0,
                        "unit": ""
                        }
                    ]
                    }

                    Rules:
                    - Keep food names generic
                    - Normalize units
                    - Missing values should be null

                    Meal:
                """;
        prompt = prompt + query;
        Map<String, Object> requestBody = Map.of(
            "model", model,
            "response_format", Map.of("type", "json_object"),
            "messages", List.of(
                Map.of(
                    "role", "user",
                    "content", List.of(
                        Map.of("type", "text", "text", prompt)
                    )
                )
            )
        );

        String rawResponse = openAiRestClient.post()
                .uri("/chat/completions")
                .body(requestBody)
                .retrieve()
                .body(String.class);

        JsonNode root = objectMapper.readTree(rawResponse);
        String content = root.path("choices").get(0).path("message").path("content").asText();
        JsonNode items = objectMapper.readTree(content).path("items");

        List<ParsedMealResponseDTO> results = new ArrayList<>();

        for (JsonNode item : items) {
            String foodName = item.path("foodName").asText(null);
            if (foodName == null) continue;

            FoodItemsLibraryEntity match = foodItemLibraryRepository.findBestMatchByTrigram(foodName);
            if (match == null) continue;

            Double quantity = item.path("quantity").isNumber()
                    ? item.path("quantity").asDouble()
                    : null;

            results.add(new ParsedMealResponseDTO(toResponseDTO(match), quantity));
        }

        return results;
    }

    private FoodItemLibraryResponseDTO toResponseDTO(FoodItemsLibraryEntity entity)
    {
        FoodItemLibraryResponseDTO dto = new FoodItemLibraryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setImageUrl(entity.getImageUrl());
        dto.setBrand(entity.getBrand());
        dto.setServingSizeQuantity(entity.getServingSizeQuantity());
        dto.setServingSizeUnit(entity.getServingSizeUnit());
        dto.setServingWeightGrams(entity.getServingWeightGrams());
        dto.setCaloriesPer100g(entity.getCaloriesPer100g());
        dto.setProteinPer100g(entity.getProteinPer100g());
        dto.setCarbohydratesPer100g(entity.getCarbohydratesPer100g());
        dto.setFatPer100g(entity.getFatPer100g());
        dto.setFiberPer100g(entity.getFiberPer100g());
        dto.setSugarPer100g(entity.getSugarPer100g());
        dto.setIsVerified(entity.getIsVerified());
        dto.setFoodItemType(entity.getFoodItemType());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }
}

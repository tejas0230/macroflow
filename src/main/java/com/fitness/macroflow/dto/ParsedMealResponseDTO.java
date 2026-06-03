package com.fitness.macroflow.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ParsedMealResponseDTO {

    private FoodItemLibraryResponseDTO foodItem;
    private Double quantity;
}

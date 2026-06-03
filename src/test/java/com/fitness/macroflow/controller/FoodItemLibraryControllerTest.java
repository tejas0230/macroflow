package com.fitness.macroflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fitness.macroflow.dto.FoodItemLibraryResponseDTO;
import com.fitness.macroflow.service.FoodItemLibraryService;

@ExtendWith(MockitoExtension.class)
class FoodItemLibraryControllerTest {

    @Mock
    private FoodItemLibraryService foodItemLibraryService;

    @InjectMocks
    private FoodItemLibraryController foodItemLibraryController;

    @Test
    void shouldReturnFoodItemsWithSearch()
    {
        FoodItemLibraryResponseDTO item = new FoodItemLibraryResponseDTO();
        item.setId(UUID.randomUUID());
        item.setName("Chicken Breast");

        Page<FoodItemLibraryResponseDTO> page = new PageImpl<>(
                List.of(item),
                PageRequest.of(0, 10),
                1);

        when(foodItemLibraryService.getAllFoodItems("chicken", 0, 10)).thenReturn(page);

        ResponseEntity<Page<FoodItemLibraryResponseDTO>> response =
                foodItemLibraryController.getAllFoodItems("chicken", 0, 10);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getTotalElements());
        assertEquals("Chicken Breast", response.getBody().getContent().get(0).getName());
        verify(foodItemLibraryService).getAllFoodItems("chicken", 0, 10);
    }

    @Test
    void shouldReturnFoodItemById()
    {
        UUID id = UUID.fromString("a1b2c3d4-e5f6-7890-abcd-ef1234567890");

        FoodItemLibraryResponseDTO item = new FoodItemLibraryResponseDTO();
        item.setId(id);
        item.setName("Brown Rice");

        when(foodItemLibraryService.getFoodItemById(id)).thenReturn(item);

        ResponseEntity<FoodItemLibraryResponseDTO> response =
                foodItemLibraryController.getFoodItemById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(id, response.getBody().getId());
        assertEquals("Brown Rice", response.getBody().getName());
        verify(foodItemLibraryService).getFoodItemById(id);
    }
}

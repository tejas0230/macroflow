package com.fitness.macroflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fitness.macroflow.dto.WeightLogRequestDTO;
import com.fitness.macroflow.dto.WeightLogResponseDTO;
import com.fitness.macroflow.service.WeightService;

@ExtendWith(MockitoExtension.class)
class WeightLogControllerTest {

    @Mock
    private WeightService weightService;

    @InjectMocks
    private WeightLogController weightLogController;

    @Test
    void shouldCreateWeightLog() throws Exception
    {
        WeightLogRequestDTO request = new WeightLogRequestDTO();
        request.setWeightInKg(77.8);
        request.setLoggedAt(LocalDateTime.of(2026, 5, 22, 10, 30, 0));

        WeightLogResponseDTO serviceResponse = new WeightLogResponseDTO();
        serviceResponse.setId(UUID.randomUUID());
        serviceResponse.setWeightInKg(77.8);
        serviceResponse.setLoggedAt(request.getLoggedAt());

        when(weightService.logWeight(any())).thenReturn(serviceResponse);

        ResponseEntity<WeightLogResponseDTO> response = weightLogController.logWeight(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(77.8, response.getBody().getWeightInKg());
        verify(weightService).logWeight(request);
    }

    @Test
    void shouldReturnLatestWeight()
    {
        WeightLogResponseDTO serviceResponse = new WeightLogResponseDTO();
        serviceResponse.setWeightInKg(75.0);
        serviceResponse.setLoggedAt(LocalDateTime.of(2026, 5, 22, 8, 0, 0));

        when(weightService.getLatestWeight()).thenReturn(serviceResponse);

        ResponseEntity<WeightLogResponseDTO> response = weightLogController.getLatestWeight();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(75.0, response.getBody().getWeightInKg());
        verify(weightService).getLatestWeight();
    }
}

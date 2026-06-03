package com.fitness.macroflow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.macroflow.dto.WeightLogRequestDTO;
import com.fitness.macroflow.dto.WeightLogResponseDTO;
import com.fitness.macroflow.service.WeightService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/weights")
public class WeightLogController {

    private final WeightService weightService;

    public WeightLogController(WeightService weightService)
    {
        this.weightService = weightService;
    }

    @PostMapping
    public ResponseEntity<WeightLogResponseDTO> logWeight(@Valid @RequestBody WeightLogRequestDTO weightLogRequestDTO)
    {
        WeightLogResponseDTO weightLogResponseDTO = weightService.logWeight(weightLogRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(weightLogResponseDTO);
    }

    @GetMapping("/latest")
    public ResponseEntity<WeightLogResponseDTO> getLatestWeight()
    {
        WeightLogResponseDTO weightLogResponseDTO = weightService.getLatestWeight();
        return ResponseEntity.status(HttpStatus.OK).body(weightLogResponseDTO); 
    }
}

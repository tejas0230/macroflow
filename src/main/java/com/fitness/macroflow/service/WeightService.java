package com.fitness.macroflow.service;

import com.fitness.macroflow.dto.WeightLogRequestDTO;
import com.fitness.macroflow.dto.WeightLogResponseDTO;

public interface WeightService {
    WeightLogResponseDTO logWeight(WeightLogRequestDTO weightLogRequestDTO);
    WeightLogResponseDTO getLatestWeight();
}

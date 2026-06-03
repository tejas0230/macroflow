package com.fitness.macroflow.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.fitness.macroflow.dto.WeightLogRequestDTO;
import com.fitness.macroflow.dto.WeightLogResponseDTO;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.entity.WeightLogEntity;
import com.fitness.macroflow.exceptions.ResourceNotFoundExcepection;
import com.fitness.macroflow.repository.WeightLogRepository;
import com.fitness.macroflow.utils.AuthenticatedUser;

@Service
public class WeightServiceImpl implements WeightService{

    private final AuthenticatedUser authenticatedUser;
    private final WeightLogRepository weightLogRepository;

    public WeightServiceImpl(AuthenticatedUser authenticatedUser, WeightLogRepository weightLogRepository)
    {
        this.authenticatedUser = authenticatedUser;
        this.weightLogRepository = weightLogRepository;
    }
    
    @Override
    public WeightLogResponseDTO logWeight(WeightLogRequestDTO weightLogRequestDTO)
    {
        WeightLogEntity weightLog = new WeightLogEntity();
        UserEntity user = authenticatedUser.getAuthenticatedUser();
        weightLog.setLoggedAt(weightLogRequestDTO.getLoggedAt());
        weightLog.setUser(user);
        weightLog.setWeightInKg(weightLogRequestDTO.getWeightInKg());

        weightLogRepository.save(weightLog);
        return toResponseDTO(weightLog);
    }

    @Override
    public WeightLogResponseDTO getLatestWeight()
    {
        UserEntity user = authenticatedUser.getAuthenticatedUser();
        return weightLogRepository
                .findByUserOrderByLoggedAtDesc(user, PageRequest.of(0, 1))
                .stream()
                .findFirst()
                .map(this::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundExcepection("No weight logs found for user"));
    }

    private WeightLogResponseDTO toResponseDTO(WeightLogEntity weightLogEntity)
    {
        WeightLogResponseDTO weightLogResponseDTO = new WeightLogResponseDTO();
        weightLogResponseDTO.setId(weightLogEntity.getId());
        weightLogResponseDTO.setLoggedAt(weightLogEntity.getLoggedAt());
        weightLogResponseDTO.setWeightInKg(weightLogEntity.getWeightInKg());
        return weightLogResponseDTO;
    }
}

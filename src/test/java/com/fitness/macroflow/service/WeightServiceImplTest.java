package com.fitness.macroflow.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fitness.macroflow.dto.WeightLogRequestDTO;
import com.fitness.macroflow.dto.WeightLogResponseDTO;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.entity.WeightLogEntity;
import com.fitness.macroflow.exceptions.ResourceNotFoundExcepection;
import com.fitness.macroflow.repository.WeightLogRepository;
import com.fitness.macroflow.utils.AuthenticatedUser;

@ExtendWith(MockitoExtension.class)
public class WeightServiceImplTest {

    @Mock
    WeightLogRepository weightLogRepository;

    @Mock
    AuthenticatedUser authenticatedUser;

    @InjectMocks
    WeightServiceImpl weightServiceImpl;

    @Test
    void shouldSaveAndReturnDTOWhenWeightIsLogged()
    {
        UserEntity fakeUser = new UserEntity();

        WeightLogRequestDTO requestDTO = new WeightLogRequestDTO();

        requestDTO.setWeightInKg(77.8);
        requestDTO.setLoggedAt(LocalDateTime.of(2026, 5, 22, 10, 30, 0));

        when(authenticatedUser.getAuthenticatedUser()).thenReturn(fakeUser);

        WeightLogResponseDTO result = weightServiceImpl.logWeight(requestDTO);

        assertEquals(77.8, result.getWeightInKg());
        assertEquals(LocalDateTime.of(2026, 5, 22, 10, 30, 0), result.getLoggedAt());

        verify(weightLogRepository).save(any(WeightLogEntity.class));

    }

    @Test
    void shouldThrowResourceNotFoundExceptionWhenNoWeightLogsExist()
    {
        UserEntity fakeUser = new UserEntity();

        when(authenticatedUser.getAuthenticatedUser()).thenReturn(fakeUser);
        when(weightLogRepository.findByUserOrderByLoggedAtDesc(any(), any())).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundExcepection.class, () -> {
            weightServiceImpl.getLatestWeight();
        });
    }

    @Test
    void shouldReturnDTOWhenWeightLogsExist()
    {
        UserEntity fakeUser = new UserEntity();

        WeightLogEntity olderLog = new WeightLogEntity();
        olderLog.setWeightInKg(70.0);
        olderLog.setLoggedAt(LocalDateTime.of(2026, 1, 1, 8, 0, 0));
        WeightLogEntity latestLog = new WeightLogEntity();
        latestLog.setWeightInKg(75.0);
        latestLog.setLoggedAt(LocalDateTime.of(2026, 5, 22, 10, 30, 0));
        // simulate DB returning them sorted: latest first
        when(authenticatedUser.getAuthenticatedUser()).thenReturn(fakeUser);
        when(weightLogRepository.findByUserOrderByLoggedAtDesc(any(), any()))
                .thenReturn(List.of(latestLog, olderLog));
        WeightLogResponseDTO result = weightServiceImpl.getLatestWeight();
        assertEquals(75.0, result.getWeightInKg());
        assertEquals(LocalDateTime.of(2026, 5, 22, 10, 30, 0), result.getLoggedAt());
    }
}

package com.fitness.macroflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fitness.macroflow.dto.DashboardDataDTO;
import com.fitness.macroflow.dto.DashboardMacroSummaryDTO;
import com.fitness.macroflow.service.DashboardService;

@ExtendWith(MockitoExtension.class)
class DashboardControllerTest {

    @Mock
    private DashboardService dashboardService;

    @InjectMocks
    private DashboardController dashboardController;

    @Test
    void shouldReturnDashboardData()
    {
        DashboardMacroSummaryDTO summary = new DashboardMacroSummaryDTO();
        summary.setTotalCalories(1800.0);
        summary.setMealCount(2);

        DashboardDataDTO dashboard = new DashboardDataDTO();
        dashboard.setDate(LocalDate.of(2026, 5, 28));
        dashboard.setTodaySummary(summary);

        when(dashboardService.getDashboardData()).thenReturn(dashboard);

        ResponseEntity<DashboardDataDTO> response = dashboardController.getDashboardData();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1800.0, response.getBody().getTodaySummary().getTotalCalories());
        assertEquals(2, response.getBody().getTodaySummary().getMealCount());
        verify(dashboardService).getDashboardData();
    }
}

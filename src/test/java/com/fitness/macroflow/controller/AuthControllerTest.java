package com.fitness.macroflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fitness.macroflow.dto.LoginRequestDTO;
import com.fitness.macroflow.dto.LoginResponseDTO;
import com.fitness.macroflow.dto.RegisterRequestDTO;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.service.AuthService;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    @Test
    void shouldRegisterUser()
    {
        RegisterRequestDTO request = new RegisterRequestDTO();
        request.setEmail("user@example.com");
        request.setPassword("password123");

        when(authService.register(any())).thenReturn(new UserEntity());

        ResponseEntity<String> response = authController.register(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("User registered successfully", response.getBody());
        verify(authService).register(request);
    }

    @Test
    void shouldLoginUser()
    {
        LoginRequestDTO request = new LoginRequestDTO();
        request.setEmail("user@example.com");
        request.setPassword("password123");

        LoginResponseDTO serviceResponse = new LoginResponseDTO();
        serviceResponse.setAccessToken("access-token");
        serviceResponse.setRefreshToken("refresh-token");

        when(authService.login(any())).thenReturn(serviceResponse);

        ResponseEntity<LoginResponseDTO> response = authController.login(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("access-token", response.getBody().getAccessToken());
        assertEquals("refresh-token", response.getBody().getRefreshToken());
        verify(authService).login(request);
    }
}

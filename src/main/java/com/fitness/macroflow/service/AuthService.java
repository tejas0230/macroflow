package com.fitness.macroflow.service;

import com.fitness.macroflow.dto.RegisterRequestDTO;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.dto.LoginRequestDTO;
import com.fitness.macroflow.dto.LoginResponseDTO;
import com.fitness.macroflow.dto.RefreshTokenRequestDTO;

public interface AuthService {

    UserEntity register(RegisterRequestDTO registerRequestDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    LoginResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO);
}

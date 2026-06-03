package com.fitness.macroflow.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.fitness.macroflow.dto.LoginRequestDTO;
import com.fitness.macroflow.dto.LoginResponseDTO;
import com.fitness.macroflow.dto.RefreshTokenRequestDTO;
import com.fitness.macroflow.dto.RegisterRequestDTO;
import com.fitness.macroflow.entity.RefreshTokenEntity;
import com.fitness.macroflow.entity.RoleEntity;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.exceptions.EmailAlreadyExistsException;
import com.fitness.macroflow.exceptions.UnauthorizedException;
import com.fitness.macroflow.repository.UserRepository;
import com.fitness.macroflow.repository.RoleRepository;
import com.fitness.macroflow.repository.RefreshTokenRepository;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    public AuthServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtService jwtService, RefreshTokenRepository refreshTokenRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    public UserEntity register(RegisterRequestDTO registerRequestDTO) {
        if(userRepository.existsByEmail(registerRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        RoleEntity role = roleRepository.findByName("ROLE_USER").orElseThrow(() -> new RuntimeException("Role not found"));

        UserEntity user = new UserEntity();
        user.setEmail(registerRequestDTO.getEmail());
        user.setPasswordHash(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(Set.of(role));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        UserEntity user = userRepository.findByEmail(loginRequestDTO.getEmail()).orElseThrow(() -> new UnauthorizedException("Invalid email or password"));
        if(!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        RefreshTokenEntity refreshTokenEntity = new RefreshTokenEntity();
        refreshTokenEntity.setToken(refreshToken);
        refreshTokenEntity.setExpiresAt(LocalDateTime.now().plusSeconds(jwtService.getRefreshTokenExpiration() / 1000));
        refreshTokenEntity.setRevoked(false);
        refreshTokenEntity.setCreatedAt(LocalDateTime.now());
        refreshTokenEntity.setUser(user);
        refreshTokenRepository.save(refreshTokenEntity);

        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setAccessToken(accessToken);
        loginResponseDTO.setRefreshToken(refreshToken);
        loginResponseDTO.setTokenType("Bearer");

        return loginResponseDTO;
    }

    @Override
    @Transactional
    public LoginResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO) {
        RefreshTokenEntity refreshTokenEntity = refreshTokenRepository.findByToken(refreshTokenRequestDTO.getRefreshToken()).orElseThrow(() -> new UnauthorizedException("Invalid refresh token"));
        if(refreshTokenEntity.getRevoked()) {
            throw new UnauthorizedException("Refresh token revoked");
        }
        if(refreshTokenEntity.getExpiresAt().isBefore(LocalDateTime.now())) {
            refreshTokenEntity.setRevoked(true);
            refreshTokenRepository.save(refreshTokenEntity);
            throw new UnauthorizedException("Refresh token expired");
        }
        String accessToken = jwtService.generateAccessToken(refreshTokenEntity.getUser());
        String refreshToken = jwtService.generateRefreshToken(refreshTokenEntity.getUser());

        refreshTokenEntity.setRevoked(true);
        refreshTokenRepository.save(refreshTokenEntity);

        RefreshTokenEntity newRefreshTokenEntity = new RefreshTokenEntity();
        newRefreshTokenEntity.setToken(refreshToken);
        newRefreshTokenEntity.setExpiresAt(LocalDateTime.now().plusSeconds(jwtService.getRefreshTokenExpiration() / 1000));
        newRefreshTokenEntity.setRevoked(false);
        newRefreshTokenEntity.setCreatedAt(LocalDateTime.now());
        newRefreshTokenEntity.setUser(refreshTokenEntity.getUser());
        refreshTokenRepository.save(newRefreshTokenEntity);

        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setAccessToken(accessToken);
        loginResponseDTO.setRefreshToken(refreshToken);
        loginResponseDTO.setTokenType("Bearer");
        return loginResponseDTO;
    }
}

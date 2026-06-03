package com.fitness.macroflow.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fitness.macroflow.dto.UpdateUserProfileRequestDTO;
import com.fitness.macroflow.dto.UserResponseDTO;
import com.fitness.macroflow.entity.UserEntity;
import com.fitness.macroflow.exceptions.ResourceNotFoundExcepection;
import com.fitness.macroflow.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserEntity getAuthenticatedUser() {
        UUID userId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundExcepection("User not found"));
    }

    private UserResponseDTO toResponseDTO(UserEntity user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setGender(user.getGender() != null ? user.getGender().name() : null);
        dto.setHeightInCm(user.getHeightInCm());
        dto.setWeightInKg(user.getWeightInKg());
        dto.setBirthDate(user.getBirthDate());
        dto.setIsOnboardingCompleted(user.getIsOnboardingCompleted());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }

    @Override
    public UserResponseDTO getCurrentUser() {
        return toResponseDTO(getAuthenticatedUser());
    }

    @Override
    @Transactional
    public void updateCurrentUser(UpdateUserProfileRequestDTO updateUserProfileRequestDTO) {
        UserEntity user = getAuthenticatedUser();
        if (updateUserProfileRequestDTO.getFullName() != null) {
            user.setFullName(updateUserProfileRequestDTO.getFullName());
        }
        if (updateUserProfileRequestDTO.getGender() != null) {
            user.setGender(updateUserProfileRequestDTO.getGender());
        }
        if (updateUserProfileRequestDTO.getHeightInCm() != null) {
            user.setHeightInCm(updateUserProfileRequestDTO.getHeightInCm());
        }
        if (updateUserProfileRequestDTO.getWeightInKg() != null) {
            user.setWeightInKg(updateUserProfileRequestDTO.getWeightInKg());
        }
        if (updateUserProfileRequestDTO.getBirthDate() != null) {
            user.setBirthDate(updateUserProfileRequestDTO.getBirthDate());
        }
        user.setIsOnboardingCompleted(user.isOnboardingCompleted());
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
}

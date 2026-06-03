package com.fitness.macroflow.service;

import com.fitness.macroflow.dto.UpdateUserProfileRequestDTO;
import com.fitness.macroflow.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO getCurrentUser();
    void updateCurrentUser(UpdateUserProfileRequestDTO updateUserProfileRequestDTO);
}

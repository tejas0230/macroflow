package com.fitness.macroflow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fitness.macroflow.dto.UpdateUserProfileRequestDTO;
import com.fitness.macroflow.dto.UserResponseDTO;
import com.fitness.macroflow.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getCurrentUser(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getCurrentUser());
    }

    @PatchMapping("/me")
    public ResponseEntity<String> updateCurrentUser(@Valid @RequestBody UpdateUserProfileRequestDTO updateUserProfileRequestDTO){
        userService.updateCurrentUser(updateUserProfileRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body("User updated successfully");
    }
}

package com.example.userservice.service;

import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse getUserById(UUID id);

    List<UserResponse> getAllUsers();

    UserResponse createUser(User user);   // Ajouter

    UserResponse updateUser(UUID id, User updatedUser); // Modifier

    void deleteUser(UUID id); // Supprimer
}


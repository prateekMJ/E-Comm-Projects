package com.app.ecom_application_microservices.service;

import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.model.ProductResponseDTO;
import com.app.ecom_application_microservices.model.UserResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserResponseDTO createUser(User user);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(User user , Long id);

}

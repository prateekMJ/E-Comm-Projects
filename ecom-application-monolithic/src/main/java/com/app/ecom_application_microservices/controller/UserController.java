package com.app.ecom_application_microservices.controller;

import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.model.UserRequestDTO;
import com.app.ecom_application_microservices.model.UserResponseDTO;
import com.app.ecom_application_microservices.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    @Autowired
    private ModelMapper modelMapper;

    @PostMapping("/users")
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO userDto) {

        User user = modelMapper.map(userDto, User.class);
        UserResponseDTO savedUser = userService.createUser(user);
        return new ResponseEntity<>(savedUser , HttpStatus.CREATED);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {

        List<UserResponseDTO> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        UserResponseDTO savedUser = userService.getUserById(id);
        return new ResponseEntity<>(savedUser, HttpStatus.OK);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@RequestBody UserRequestDTO userRequestDTO , @PathVariable Long id) {

        User user =  modelMapper.map(userRequestDTO, User.class);
        UserResponseDTO saveduser = userService.updateUser(user , id);
        return new ResponseEntity<>(saveduser , HttpStatus.OK);
    }
}

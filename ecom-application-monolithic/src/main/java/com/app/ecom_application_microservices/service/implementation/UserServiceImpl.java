package com.app.ecom_application_microservices.service.implementation;

import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.exception.ResourceNotFoundException;
import com.app.ecom_application_microservices.model.UserResponseDTO;
import com.app.ecom_application_microservices.repository.UserRepository;
import com.app.ecom_application_microservices.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserResponseDTO createUser(User user) {
        User savedUser = userRepository.save(user);
        UserResponseDTO savedUserResponseDTO = modelMapper.map(savedUser, UserResponseDTO.class);
        return savedUserResponseDTO;
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> userResponseDTO = userRepository.findAll()
                .stream().map(u -> modelMapper.map(u, UserResponseDTO.class))
                .toList();
        return userResponseDTO;
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User savedUesr = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User having ID :" + id + " does not exist" , HttpStatus.NOT_FOUND));

        UserResponseDTO userResponseDTO = modelMapper.map(savedUesr, UserResponseDTO.class);
        return userResponseDTO;
    }

    @Override
    public UserResponseDTO updateUser(User user , Long id) {
        User savedUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User having ID :" + id + " does not exist" , HttpStatus.NOT_FOUND));

        savedUser.setFirstName(user.getFirstName());
        savedUser.setLastName(user.getLastName());
        savedUser.setEmail(user.getEmail());
        savedUser.setPhone(user.getPhone());

        User updatedUser = userRepository.save(savedUser);
        UserResponseDTO userResponseDTO = modelMapper.map(updatedUser, UserResponseDTO.class);

        return userResponseDTO;

    }
}

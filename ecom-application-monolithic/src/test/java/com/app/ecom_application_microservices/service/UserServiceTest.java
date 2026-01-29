package com.app.ecom_application_microservices.service;

import com.app.ecom_application_microservices.constant.UserRole;
import com.app.ecom_application_microservices.entity.Address;
import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.exception.ResourceNotFoundException;
import com.app.ecom_application_microservices.model.AddressRequestDTO;
import com.app.ecom_application_microservices.model.UserResponseDTO;
import com.app.ecom_application_microservices.repository.UserRepository;
import com.app.ecom_application_microservices.service.implementation.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private UserService userService = new UserServiceImpl();

    User user;

    UserResponseDTO userResponseDTO;

    @BeforeEach
    public void init(){
        user = new User();
        user.setId(1L);
        user.setFirstName("FirstName");
        user.setLastName("LastName");
        user.setEmail("Email");
        user.setPhone("Phone");
        user.setRole(UserRole.CUSTOMER);

        Address address = new Address();
        address.setCity("City");
        address.setState("State");
        address.setStreet("Street");
        user.setAddress(address);

        userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(1L);
        userResponseDTO.setFirstName("FirstName");
        userResponseDTO.setLastName("LastName");
        userResponseDTO.setEmail("Email");
        userResponseDTO.setPhone("Phone");
        userResponseDTO.setRole(UserRole.CUSTOMER);

        AddressRequestDTO addressRequestDTO = new  AddressRequestDTO();
        addressRequestDTO.setCity("City");
        addressRequestDTO.setState("State");
        addressRequestDTO.setStreet("Street");
        userResponseDTO.setAddress(addressRequestDTO);
    }

    @Test
    public void createUserMethodCreatesUserSuccessfully() {

        Mockito.when(userRepository.save(user)).thenReturn(user);
        Mockito.when(modelMapper.map(user, UserResponseDTO.class)).thenReturn(userResponseDTO);

        UserResponseDTO savedUser = userService.createUser(user);

        Assertions.assertEquals(user.getId() , savedUser.getId());
    }

    @Test
    public void createUserSuccessfully() {

        UserResponseDTO savedUser = userService.createUser(user);
        Mockito.verify(userRepository, Mockito.times(1)).save(Mockito.any(User.class));
    }

    @Test
    public void getAllUsersSuccessfully() {
        Mockito.when(userRepository.findAll()).thenReturn(List.of(user));
        Mockito.when(modelMapper.map(user, UserResponseDTO.class)).thenReturn(userResponseDTO);

        List<UserResponseDTO> userResponseDTOs = userService.getAllUsers();

        Assertions.assertNotNull(userResponseDTOs);
        Assertions.assertEquals(1 , userResponseDTOs.size());
    }

    @Test
    public void getUserByIdSuccessfully() {
        Mockito.when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        Mockito.when(modelMapper.map(user, UserResponseDTO.class)).thenReturn(userResponseDTO);

        UserResponseDTO userResponseDTO = userService.getUserById(user.getId());

        Assertions.assertNotNull(userResponseDTO);
        Assertions.assertEquals(user.getFirstName() , userResponseDTO.getFirstName());
        Assertions.assertEquals(user.getLastName() , userResponseDTO.getLastName());
    }

    @Test
    public void getUserByIdShouldThrowExceptionIfUserDoesNotExist() {

        ResourceNotFoundException resourceNotFoundException = Assertions.assertThrows(ResourceNotFoundException.class ,
                () -> { userService.getUserById(10L); });
        Assertions.assertEquals("User having ID :10 does not exist" , resourceNotFoundException.getMessage());
        Mockito.verify(userRepository, Mockito.times(1)).findById(10L);
    }

    @Test
    public void updateUserByFirstName() {

        User userToBeUpdated = new User();
        userToBeUpdated.setId(1L);
        userToBeUpdated.setFirstName("Prateek");

        UserResponseDTO updatedUserResponseDTO = new UserResponseDTO();
        updatedUserResponseDTO.setId(1L);
        updatedUserResponseDTO.setFirstName("Prateek");

        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(userToBeUpdated));
        Mockito.when(userRepository.save(userToBeUpdated)).thenReturn(userToBeUpdated);
        Mockito.when(modelMapper.map(userToBeUpdated, UserResponseDTO.class)).thenReturn(updatedUserResponseDTO);

        UserResponseDTO userResponseDTO1 = userService.updateUser(userToBeUpdated , 1L);
        Mockito.verify(userRepository, Mockito.times(1)).findById(1L);
        Assertions.assertEquals("Prateek" , userResponseDTO1.getFirstName());

    }


    @Test
    public void updateUserByIdShouldThrowExceptionIfUserDoesNotExist() {

        User userToBeUpdated = new User();
        userToBeUpdated.setId(10L);
        userToBeUpdated.setFirstName("FirstName");
        ResourceNotFoundException resourceNotFoundException = Assertions.assertThrows(ResourceNotFoundException.class ,
                () -> { userService.updateUser(userToBeUpdated, 10L); });
        Assertions.assertEquals("User having ID :10 does not exist" , resourceNotFoundException.getMessage());
        Mockito.verify(userRepository, Mockito.times(1)).findById(10L);
    }
}

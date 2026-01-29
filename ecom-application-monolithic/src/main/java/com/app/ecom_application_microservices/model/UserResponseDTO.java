package com.app.ecom_application_microservices.model;

import com.app.ecom_application_microservices.constant.UserRole;
import lombok.Data;

@Data
public class UserResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressRequestDTO address;
}

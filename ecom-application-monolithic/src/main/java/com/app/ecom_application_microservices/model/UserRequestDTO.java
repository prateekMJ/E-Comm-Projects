package com.app.ecom_application_microservices.model;

import lombok.Data;

@Data
public class UserRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressRequestDTO address;
}

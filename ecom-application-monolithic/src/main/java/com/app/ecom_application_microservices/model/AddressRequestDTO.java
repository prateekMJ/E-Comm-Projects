package com.app.ecom_application_microservices.model;

import lombok.Data;

@Data
public class AddressRequestDTO {

    private String country;
    private String state;
    private String city;
    private String street;
    private String zipcode;
}

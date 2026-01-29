package com.app.ecom_application_microservices.model;

import lombok.Data;

@Data
public class CartItemRequestDTO {

    private Long productId;
    private Integer quantity;
}

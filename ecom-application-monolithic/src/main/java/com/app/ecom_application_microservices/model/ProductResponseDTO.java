package com.app.ecom_application_microservices.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String imageUrl;
    private String description;
    private Integer stockQuantity;
    private BigDecimal price;
    private String category;
    private Boolean active;

}

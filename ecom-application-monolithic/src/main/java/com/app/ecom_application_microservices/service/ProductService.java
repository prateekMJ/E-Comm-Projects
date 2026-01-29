package com.app.ecom_application_microservices.service;

import com.app.ecom_application_microservices.model.ProductRequestDTO;
import com.app.ecom_application_microservices.model.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO);

    ProductResponseDTO updateProduct(ProductRequestDTO productRequestDTO , Long id);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    void deleteProductById(Long id);
}

package com.app.ecom_application_microservices.service.implementation;

import com.app.ecom_application_microservices.entity.Product;
import com.app.ecom_application_microservices.exception.ResourceNotFoundException;
import com.app.ecom_application_microservices.model.ProductRequestDTO;
import com.app.ecom_application_microservices.model.ProductResponseDTO;
import com.app.ecom_application_microservices.repository.ProductRepository;
import com.app.ecom_application_microservices.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ModelMapper modelMapper;

    @Override
    public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO) {
        Product product = modelMapper.map(productRequestDTO, Product.class);
        Product savedProduct = productRepository.save(product);

        ProductResponseDTO productResponseDTO = modelMapper.map(savedProduct, ProductResponseDTO.class);
        return  productResponseDTO;
    }

    @Override
    public ProductResponseDTO updateProduct(ProductRequestDTO productRequestDTO , Long id) {

        Product savedProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with ID : " + id + " does not exist" , HttpStatus.NOT_FOUND));

        savedProduct.setName(productRequestDTO.getName());
        savedProduct.setPrice(productRequestDTO.getPrice());
        savedProduct.setCategory(productRequestDTO.getCategory());
        savedProduct.setDescription(productRequestDTO.getDescription());
        savedProduct.setImageUrl(productRequestDTO.getImageUrl());
        savedProduct.setStockQuantity(productRequestDTO.getStockQuantity());

        Product updateProduct = productRepository.save(savedProduct);

        ProductResponseDTO productResponseDTO = modelMapper.map(updateProduct, ProductResponseDTO.class);
        return  productResponseDTO;
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findByActiveTrue();
        List<ProductResponseDTO> productsDTO = products.stream()
                .map(pdt -> modelMapper.map(pdt ,  ProductResponseDTO.class))
                .toList();

        return productsDTO;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findByIdAndActiveTrue(id);

        if(product == null){
            throw new ResourceNotFoundException("Product with ID : " + id + " does not exist" , HttpStatus.NOT_FOUND);
        }

        return modelMapper.map(product, ProductResponseDTO.class);
    }

    @Override
    public void deleteProductById(Long id) {
        Product product = productRepository.findByIdAndActiveTrue(id);

        if(product == null){
            throw new ResourceNotFoundException("Product with ID : " + id + " does not exist" , HttpStatus.NOT_FOUND);
        }

        productRepository.delete(product);

    }
}

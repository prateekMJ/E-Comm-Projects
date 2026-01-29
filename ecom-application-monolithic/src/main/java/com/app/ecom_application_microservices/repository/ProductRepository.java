package com.app.ecom_application_microservices.repository;

import com.app.ecom_application_microservices.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();

    Product findByIdAndActiveTrue(Long id);
}

package com.app.ecom_application_microservices.repository;

import com.app.ecom_application_microservices.entity.CartItem;
import com.app.ecom_application_microservices.entity.Product;
import com.app.ecom_application_microservices.entity.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends CrudRepository<CartItem,Long> {

    CartItem findByUserAndProduct(User user, Product product);

    @Modifying
    void deleteByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    void deleteByUser(User user);
}

package com.app.ecom_application_microservices.service;

import com.app.ecom_application_microservices.entity.CartItem;
import com.app.ecom_application_microservices.model.CartItemRequestDTO;

import java.util.List;

public interface CartService {
    boolean addToCart(String userId, CartItemRequestDTO cartItemRequestDTO);

    boolean removeFromCart(String userId, String productId);

    List<CartItem> getCart(String userId);

    void clearCart(String userId);
}

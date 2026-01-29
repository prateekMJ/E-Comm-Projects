package com.app.ecom_application_microservices.service.implementation;

import com.app.ecom_application_microservices.entity.CartItem;
import com.app.ecom_application_microservices.entity.Product;
import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.model.CartItemRequestDTO;
import com.app.ecom_application_microservices.repository.CartItemRepository;
import com.app.ecom_application_microservices.repository.ProductRepository;
import com.app.ecom_application_microservices.repository.UserRepository;
import com.app.ecom_application_microservices.service.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;

    private final ProductRepository productRepository;

    private final UserRepository userRepository;

    @Override
    public boolean addToCart(String userId, CartItemRequestDTO cartItemRequestDTO) {

        // Look for product
        Optional<Product> productOpt = productRepository.findById(cartItemRequestDTO.getProductId());
        if(productOpt.isEmpty()){
            return false;
        }

        Product product = productOpt.get();
        if(product.getStockQuantity() < cartItemRequestDTO.getQuantity()){
            return false;
        }

        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if(userOpt.isEmpty()){
            return false;
        }

        User user = userOpt.get();

        CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user , product);
        if(existingCartItem != null){
            existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequestDTO.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));

            cartItemRepository.save(existingCartItem);
        }else{
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemRequestDTO.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));

            cartItemRepository.save(cartItem);
        }

        return true;
    }

    @Override
    @Transactional
    public boolean removeFromCart(String userId, String productId) {

        // Look for product
        Optional<Product> productOpt = productRepository.findById(Long.valueOf(productId));
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

        if(productOpt.isPresent() && userOpt.isPresent()){
            cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
            return true;
        }

        return false;
    }

    @Override
    public List<CartItem> getCart(String userId) {
        return userRepository.findById(Long.valueOf(userId))
                .map(cartItemRepository::findByUser)
                .orElseGet(List::of);
    }

    @Override
    public void clearCart(String userId) {
        userRepository.findById(Long.valueOf(userId))
        .ifPresent(cartItemRepository::deleteByUser);
    }
}

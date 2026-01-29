package com.app.ecom_application_microservices.controller;

import com.app.ecom_application_microservices.entity.CartItem;
import com.app.ecom_application_microservices.model.CartItemRequestDTO;
import com.app.ecom_application_microservices.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId,
                                          @RequestBody CartItemRequestDTO cartItemRequestDTO){
        if(!cartService.addToCart(userId , cartItemRequestDTO)){
            return ResponseEntity.badRequest().body("Product Out of Stock or User not found");
        };
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<String> removeFromCart(@RequestHeader("X-User-ID") String userId,
                                            @PathVariable String productId){
        if(!cartService.removeFromCart(userId , productId)){
            return ResponseEntity.notFound().build();
        };
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<List<CartItem>> getCart(
            @RequestHeader("X-User-ID") String userId){

        return ResponseEntity.ok(cartService.getCart(userId));
    }
}

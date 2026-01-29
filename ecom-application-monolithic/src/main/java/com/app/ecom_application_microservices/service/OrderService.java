package com.app.ecom_application_microservices.service;

import com.app.ecom_application_microservices.model.OrderResponse;
import java.util.Optional;

public interface OrderService {
    Optional<OrderResponse> createOrder(String userId);
}

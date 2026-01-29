package com.app.ecom_application_microservices.service.implementation;

import com.app.ecom_application_microservices.constant.OrderStatus;
import com.app.ecom_application_microservices.entity.CartItem;
import com.app.ecom_application_microservices.entity.Order;
import com.app.ecom_application_microservices.entity.OrderItem;
import com.app.ecom_application_microservices.entity.User;
import com.app.ecom_application_microservices.model.OrderItemDTO;
import com.app.ecom_application_microservices.model.OrderResponse;
import com.app.ecom_application_microservices.repository.OrderRepository;
import com.app.ecom_application_microservices.repository.UserRepository;
import com.app.ecom_application_microservices.service.CartService;
import com.app.ecom_application_microservices.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;


    @Override
    public Optional<OrderResponse> createOrder(String userId) {
        // Validate for cart items
        List<CartItem> cartItems = cartService.getCart(userId);
        if(cartItems.isEmpty()){
            return Optional.empty();
        }

        // Validate for user
        Optional<User> userOptional = userRepository.findById(Long.valueOf(userId));
        if(userOptional.isEmpty()){
            return Optional.empty();
        }

        User user = userOptional.get();

        // Calculate total price
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        // Create order
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalPrice);
        order.setStatus(OrderStatus.CONFIRMED);
        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProduct(),
                        item.getQuantity(),
                        item.getPrice(),
                        order
                ))
                .toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);


        // clear the cart once order is placed successfully
        cartService.clearCart(userId);

        return Optional.of(createOrderResponse(savedOrder));
    }

    private OrderResponse createOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(orderItem -> new OrderItemDTO(
                                orderItem.getId(),
                                orderItem.getProduct().getId(),
                                orderItem.getQuantity(),
                                orderItem.getPrice(),
                                orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity()))
                        )).toList(),
                order.getCreatedAt()
        );
    }
}

package com.example.firstproject.service;

import com.example.firstproject.model.Cart;
import com.example.firstproject.model.Order;
import com.example.firstproject.repository.CartRepository;
import com.example.firstproject.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository,
                        CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.cartService = cartService;
    }

    public Order placeOrder(String userId, String deliveryAddress) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // convert cart items to order items
        List<Order.OrderItem> orderItems = cart.getItems().stream()
                .map(i -> new Order.OrderItem(
                        i.getMenuItemId(),
                        i.getName(),
                        i.getPrice(),
                        i.getQuantity()))
                .collect(Collectors.toList());

        Order order = new Order(
                userId,
                cart.getRestaurantId(),
                orderItems,
                cart.getTotalPrice(),
                deliveryAddress
        );

        Order savedOrder = orderRepository.save(order);

        // clear cart after placing order
        cartService.clearCart(userId);

        return savedOrder;
    }

    public List<Order> getMyOrders(String userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Order> getRestaurantOrders(String restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrderStatus(String orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }
}
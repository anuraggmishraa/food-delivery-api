package com.example.firstproject.repository;

import com.example.firstproject.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByUserId(String userId);
    List<Order> findByRestaurantId(String restaurantId);
    List<Order> findByStatus(String status);
    List<Order> findByUserIdOrderByCreatedAtDesc(String userId);
}
package com.example.firstproject.repository;

import com.example.firstproject.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByRestaurantId(String restaurantId);
    List<Review> findByUserId(String userId);
    boolean existsByUserIdAndRestaurantId(String userId, String restaurantId);
}
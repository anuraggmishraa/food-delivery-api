package com.example.firstproject.service;

import com.example.firstproject.model.Restaurant;
import com.example.firstproject.model.Review;
import com.example.firstproject.repository.RestaurantRepository;
import com.example.firstproject.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final RestaurantRepository restaurantRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         RestaurantRepository restaurantRepository) {
        this.reviewRepository = reviewRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public Review addReview(String userId, String restaurantId,
                            int rating, String comment) {
        if (reviewRepository.existsByUserIdAndRestaurantId(userId, restaurantId)) {
            throw new IllegalArgumentException("You have already reviewed this restaurant");
        }

        Review review = new Review(userId, restaurantId, rating, comment);
        Review savedReview = reviewRepository.save(review);

        // update restaurant rating
        updateRestaurantRating(restaurantId);

        return savedReview;
    }

    public List<Review> getRestaurantReviews(String restaurantId) {
        return reviewRepository.findByRestaurantId(restaurantId);
    }

    public List<Review> getMyReviews(String userId) {
        return reviewRepository.findByUserId(userId);
    }

    private void updateRestaurantRating(String restaurantId) {
        List<Review> reviews = reviewRepository.findByRestaurantId(restaurantId);

        double avgRating = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        restaurant.setRating(Math.round(avgRating * 10.0) / 10.0);
        restaurantRepository.save(restaurant);
    }
}
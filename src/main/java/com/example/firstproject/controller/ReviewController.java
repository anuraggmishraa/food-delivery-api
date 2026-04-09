package com.example.firstproject.controller;

import com.example.firstproject.model.Review;
import com.example.firstproject.model.User;
import com.example.firstproject.service.ReviewService;
import com.example.firstproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/restaurants/{restaurantId}/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserService userService;

    public ReviewController(ReviewService reviewService, UserService userService) {
        this.reviewService = reviewService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Review> addReview(@PathVariable String restaurantId,
                                            @RequestBody ReviewRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        Review review = reviewService.addReview(
                user.getId(),
                restaurantId,
                request.getRating(),
                request.getComment()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(review);
    }

    @GetMapping
    public ResponseEntity<List<Review>> getReviews(@PathVariable String restaurantId) {
        return ResponseEntity.ok(reviewService.getRestaurantReviews(restaurantId));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Review>> getMyReviews() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(reviewService.getMyReviews(user.getId()));
    }

    static class ReviewRequest {
        private int rating;
        private String comment;

        public int getRating() { return rating; }
        public String getComment() { return comment; }
    }
}
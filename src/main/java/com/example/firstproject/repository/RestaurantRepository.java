package com.example.firstproject.repository;

import com.example.firstproject.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends MongoRepository<Restaurant, String> {
    List<Restaurant> findByIsOpenTrue();
    List<Restaurant> findByCuisine(String cuisine);
    List<Restaurant> findByOwnerIdAndIsOpenTrue(String ownerId, boolean isOpen);
    List<Restaurant> findByNameContainingIgnoreCase(String name);
    Optional<Restaurant> findByOwnerId(String ownerId);
}
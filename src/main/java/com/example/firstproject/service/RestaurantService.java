package com.example.firstproject.service;

import com.example.firstproject.model.Restaurant;
import com.example.firstproject.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant createRestaurant(String name, String description, String cuisine,
                                       String address, String phone, String ownerId,
                                       String openingTime, String closingTime) {
        return restaurantRepository.save(
                new Restaurant(name, description, cuisine, address,
                        phone, ownerId, openingTime, closingTime)
        );
    }

    public List<Restaurant> getAllOpenRestaurants() {
        return restaurantRepository.findByIsOpenTrue();
    }

    public List<Restaurant> searchByName(String name) {
        return restaurantRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Restaurant> getByCuisine(String cuisine) {
        return restaurantRepository.findByCuisine(cuisine);
    }

    public Restaurant getRestaurantById(String id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public Restaurant updateRestaurant(String id, String ownerId, String name,
                                       String description, String cuisine,
                                       String address, String phone,
                                       String openingTime, String closingTime) {
        Restaurant restaurant = getRestaurantById(id);

        // only owner can update
        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        restaurant.setName(name);
        restaurant.setDescription(description);
        restaurant.setCuisine(cuisine);
        restaurant.setAddress(address);
        restaurant.setPhone(phone);
        restaurant.setOpeningTime(openingTime);
        restaurant.setClosingTime(closingTime);

        return restaurantRepository.save(restaurant);
    }

    public Restaurant toggleOpen(String id, String ownerId) {
        Restaurant restaurant = getRestaurantById(id);

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        restaurant.setOpen(!restaurant.isOpen());
        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(String id, String ownerId) {
        Restaurant restaurant = getRestaurantById(id);

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        restaurantRepository.delete(restaurant);
    }
}
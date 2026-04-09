package com.example.firstproject.service;

import com.example.firstproject.model.MenuItem;
import com.example.firstproject.model.Restaurant;
import com.example.firstproject.repository.MenuItemRepository;
import com.example.firstproject.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuService(MenuItemRepository menuItemRepository,
                       RestaurantRepository restaurantRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public MenuItem addMenuItem(String restaurantId, String ownerId, String name,
                                String description, double price,
                                String category, boolean isVeg) {
        com.example.firstproject.model.Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        return menuItemRepository.save(
                new MenuItem(restaurantId, name, description, price, category, isVeg)
        );
    }

    public List<MenuItem> getMenu(String restaurantId) {
        return menuItemRepository.findByRestaurantIdAndIsAvailableTrue(restaurantId);
    }

    public List<MenuItem> getMenuByCategory(String restaurantId, String category) {
        return menuItemRepository.findByRestaurantIdAndCategory(restaurantId, category);
    }

    public List<MenuItem> getVegMenu(String restaurantId) {
        return menuItemRepository.findByRestaurantIdAndIsVegTrue(restaurantId);
    }

    public MenuItem updateMenuItem(String itemId, String ownerId, String name,
                                   String description, double price,
                                   String category, boolean isVeg) {
        MenuItem item = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        Restaurant restaurant = restaurantRepository.findById(item.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        item.setName(name);
        item.setDescription(description);
        item.setPrice(price);
        item.setCategory(category);
        item.setVeg(isVeg);

        return menuItemRepository.save(item);
    }

    public MenuItem toggleAvailability(String itemId, String ownerId) {
        MenuItem item = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        Restaurant restaurant = restaurantRepository.findById(item.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        item.setAvailable(!item.isAvailable());
        return menuItemRepository.save(item);
    }

    public void deleteMenuItem(String itemId, String ownerId) {
        MenuItem item = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        Restaurant restaurant = restaurantRepository.findById(item.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("You are not the owner of this restaurant");
        }

        menuItemRepository.delete(item);
    }
}
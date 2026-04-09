package com.example.firstproject.controller;

import com.example.firstproject.model.Restaurant;
import com.example.firstproject.model.User;
import com.example.firstproject.service.RestaurantService;
import com.example.firstproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final UserService userService;

    public RestaurantController(RestaurantService restaurantService,
                                UserService userService) {
        this.restaurantService = restaurantService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllOpenRestaurants());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> search(@RequestParam String name) {
        return ResponseEntity.ok(restaurantService.searchByName(name));
    }

    @GetMapping("/cuisine")
    public ResponseEntity<List<Restaurant>> getByCuisine(@RequestParam String type) {
        return ResponseEntity.ok(restaurantService.getByCuisine(type));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getById(@PathVariable String id) {
        return ResponseEntity.ok(restaurantService.getRestaurantById(id));
    }

    @PostMapping
    public ResponseEntity<Restaurant> create(@RequestBody CreateRestaurantRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);

        Restaurant restaurant = restaurantService.createRestaurant(
                request.getName(),
                request.getDescription(),
                request.getCuisine(),
                request.getAddress(),
                request.getPhone(),
                user.getId(),
                request.getOpeningTime(),
                request.getClosingTime()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurant);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> update(@PathVariable String id,
                                             @RequestBody CreateRestaurantRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);

        Restaurant restaurant = restaurantService.updateRestaurant(
                id,
                user.getId(),
                request.getName(),
                request.getDescription(),
                request.getCuisine(),
                request.getAddress(),
                request.getPhone(),
                request.getOpeningTime(),
                request.getClosingTime()
        );
        return ResponseEntity.ok(restaurant);
    }

    @PutMapping("/{id}/toggle")
    public ResponseEntity<Restaurant> toggleOpen(@PathVariable String id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(restaurantService.toggleOpen(id, user.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        restaurantService.deleteRestaurant(id, user.getId());
        return ResponseEntity.ok("Restaurant deleted successfully");
    }

    static class CreateRestaurantRequest {
        private String name;
        private String description;
        private String cuisine;
        private String address;
        private String phone;
        private String openingTime;
        private String closingTime;

        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getCuisine() { return cuisine; }
        public String getAddress() { return address; }
        public String getPhone() { return phone; }
        public String getOpeningTime() { return openingTime; }
        public String getClosingTime() { return closingTime; }
    }
}
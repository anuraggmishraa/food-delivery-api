package com.example.firstproject.controller;

import com.example.firstproject.model.MenuItem;
import com.example.firstproject.model.User;
import com.example.firstproject.service.MenuService;
import com.example.firstproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/restaurants/{restaurantId}/menu")
public class MenuController {

    private final MenuService menuService;
    private final UserService userService;

    public MenuController(MenuService menuService, UserService userService) {
        this.menuService = menuService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> getMenu(@PathVariable String restaurantId) {
        return ResponseEntity.ok(menuService.getMenu(restaurantId));
    }

    @GetMapping("/category")
    public ResponseEntity<List<MenuItem>> getByCategory(@PathVariable String restaurantId,
                                                        @RequestParam String name) {
        return ResponseEntity.ok(menuService.getMenuByCategory(restaurantId, name));
    }

    @GetMapping("/veg")
    public ResponseEntity<List<MenuItem>> getVegMenu(@PathVariable String restaurantId) {
        return ResponseEntity.ok(menuService.getVegMenu(restaurantId));
    }

    @PostMapping
    public ResponseEntity<MenuItem> addItem(@PathVariable String restaurantId,
                                            @RequestBody MenuItemRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);

        MenuItem item = menuService.addMenuItem(
                restaurantId,
                user.getId(),
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCategory(),
                request.isVeg()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<MenuItem> updateItem(@PathVariable String restaurantId,
                                               @PathVariable String itemId,
                                               @RequestBody MenuItemRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);

        MenuItem item = menuService.updateMenuItem(
                itemId,
                user.getId(),
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCategory(),
                request.isVeg()
        );
        return ResponseEntity.ok(item);
    }

    @PutMapping("/{itemId}/toggle")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable String itemId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(menuService.toggleAvailability(itemId, user.getId()));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<String> deleteItem(@PathVariable String itemId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        menuService.deleteMenuItem(itemId, user.getId());
        return ResponseEntity.ok("Menu item deleted successfully");
    }

    static class MenuItemRequest {
        private String name;
        private String description;
        private double price;
        private String category;
        private boolean isVeg;

        public String getName() { return name; }
        public String getDescription() { return description; }
        public double getPrice() { return price; }
        public String getCategory() { return category; }
        public boolean isVeg() { return isVeg; }
    }
}
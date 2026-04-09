package com.example.firstproject.controller;

import com.example.firstproject.model.Cart;
import com.example.firstproject.model.User;
import com.example.firstproject.service.CartService;
import com.example.firstproject.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final UserService userService;

    public CartController(CartService cartService, UserService userService) {
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Cart> getCart() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(cartService.getCart(user.getId()));
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addItem(@RequestBody CartRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(
                cartService.addItem(user.getId(), request.getMenuItemId(), request.getQuantity())
        );
    }

    @DeleteMapping("/remove/{menuItemId}")
    public ResponseEntity<Cart> removeItem(@PathVariable String menuItemId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(cartService.removeItem(user.getId(), menuItemId));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<String> clearCart() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByUsername(username);
        cartService.clearCart(user.getId());
        return ResponseEntity.ok("Cart cleared successfully");
    }

    static class CartRequest {
        private String menuItemId;
        private int quantity;

        public String getMenuItemId() { return menuItemId; }
        public int getQuantity() { return quantity; }
    }
}
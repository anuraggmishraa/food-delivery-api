package com.example.firstproject.service;

import com.example.firstproject.model.Cart;
import com.example.firstproject.model.MenuItem;
import com.example.firstproject.repository.CartRepository;
import com.example.firstproject.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final MenuItemRepository menuItemRepository;

    public CartService(CartRepository cartRepository,
                       MenuItemRepository menuItemRepository) {
        this.cartRepository = cartRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public Cart getCart(String userId) {
        return cartRepository.findByUserId(userId)
                .orElse(new Cart(userId, null));
    }

    public Cart addItem(String userId, String menuItemId, int quantity) {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        if (!menuItem.isAvailable()) {
            throw new RuntimeException("Menu item is not available");
        }

        Cart cart = cartRepository.findByUserId(userId)
                .orElse(new Cart(userId, menuItem.getRestaurantId()));

        // clear cart if ordering from different restaurant
        if (cart.getRestaurantId() != null &&
                !cart.getRestaurantId().equals(menuItem.getRestaurantId())) {
            cart.setItems(new ArrayList<>());
            cart.setTotalPrice(0.0);
            cart.setRestaurantId(menuItem.getRestaurantId());
        }

        // check if item already in cart
        boolean itemExists = false;
        for (Cart.CartItem item : cart.getItems()) {
            if (item.getMenuItemId().equals(menuItemId)) {
                item.setQuantity(item.getQuantity() + quantity);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            cart.getItems().add(
                    new Cart.CartItem(menuItemId, menuItem.getName(),
                            menuItem.getPrice(), quantity)
            );
        }

        // recalculate total
        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
        cart.setTotalPrice(total);

        return cartRepository.save(cart);
    }

    public Cart removeItem(String userId, String menuItemId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getItems().removeIf(i -> i.getMenuItemId().equals(menuItemId));

        // recalculate total
        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
        cart.setTotalPrice(total);

        return cartRepository.save(cart);
    }

    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }
}
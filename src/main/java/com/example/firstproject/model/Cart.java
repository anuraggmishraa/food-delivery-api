package com.example.firstproject.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "carts")
public class Cart {

    @Id
    private String id;

    private String userId;          // links to User
    private String restaurantId;    // can only order from one restaurant at a time
    private List<CartItem> items = new ArrayList<>();
    private double totalPrice;

    public Cart() {}

    public Cart(String userId, String restaurantId) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalPrice = 0.0;
    }

    // ← Inner class — no need for separate file
    public static class CartItem {
        private String menuItemId;
        private String name;
        private double price;
        private int quantity;

        public CartItem() {}

        public CartItem(String menuItemId, String name, double price, int quantity) {
            this.menuItemId = menuItemId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getMenuItemId() { return menuItemId; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }

        public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }
        public void setName(String name) { this.name = name; }
        public void setPrice(double price) { this.price = price; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getRestaurantId() { return restaurantId; }
    public List<CartItem> getItems() { return items; }
    public double getTotalPrice() { return totalPrice; }

    public void setId(String id) { this.id = id; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
}
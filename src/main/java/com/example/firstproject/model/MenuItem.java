package com.example.firstproject.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "menu_items")
public class MenuItem {

    @Id
    private String id;

    private String restaurantId;  // links to Restaurant
    private String name;
    private String description;
    private double price;
    private String category;      // e.g "Starters", "Main Course", "Desserts"
    private boolean isAvailable;
    private String imageUrl;
    private boolean isVeg;

    public MenuItem() {}

    public MenuItem(String restaurantId, String name, String description,
                    double price, String category, boolean isVeg) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.isVeg = isVeg;
        this.isAvailable = true;
    }

    public String getId() { return id; }
    public String getRestaurantId() { return restaurantId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return isAvailable; }
    public String getImageUrl() { return imageUrl; }
    public boolean isVeg() { return isVeg; }

    public void setId(String id) { this.id = id; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(double price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setVeg(boolean veg) { isVeg = veg; }
}
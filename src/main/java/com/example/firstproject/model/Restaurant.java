package com.example.firstproject.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.util.List;

@Document(collection = "restaurants")
public class Restaurant {

    @Id
    private String id;

    @Indexed
    private String name;

    private String description;
    private String cuisine;
    private String address;
    private String phone;
    private String ownerId;       // links to User who owns this restaurant
    private double rating;
    private boolean isOpen;
    private String openingTime;   // e.g "09:00"
    private String closingTime;   // e.g "22:00"
    private List<String> imageUrls;

    public Restaurant() {}

    public Restaurant(String name, String description, String cuisine,
                      String address, String phone, String ownerId,
                      String openingTime, String closingTime) {
        this.name = name;
        this.description = description;
        this.cuisine = cuisine;
        this.address = address;
        this.phone = phone;
        this.ownerId = ownerId;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.rating = 0.0;
        this.isOpen = true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCuisine() { return cuisine; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getOwnerId() { return ownerId; }
    public double getRating() { return rating; }
    public boolean isOpen() { return isOpen; }
    public String getOpeningTime() { return openingTime; }
    public String getClosingTime() { return closingTime; }
    public List<String> getImageUrls() { return imageUrls; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public void setRating(double rating) { this.rating = rating; }
    public void setOpen(boolean open) { isOpen = open; }
    public void setOpeningTime(String openingTime) { this.openingTime = openingTime; }
    public void setClosingTime(String closingTime) { this.closingTime = closingTime; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
}
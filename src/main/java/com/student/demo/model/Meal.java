package com.student.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Meal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Meal name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;
    
    @Enumerated(EnumType.STRING)
    private MealType type;
    
    @Enumerated(EnumType.STRING)
    private MealCategory category;
    
    private String imageUrl;
    
    private Boolean available = true;
    
    private LocalDateTime createdDate = LocalDateTime.now();
    
    public Meal() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public MealType getType() { return type; }
    public void setType(MealType type) { this.type = type; }
    
    public MealCategory getCategory() { return category; }
    public void setCategory(MealCategory category) { this.category = category; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}

enum MealType {
    BREAKFAST, LUNCH, DINNER, SNACK
}

enum MealCategory {
    VEG, NON_VEG, VEGAN, GLUTEN_FREE
}
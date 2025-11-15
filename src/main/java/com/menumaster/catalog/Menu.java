package com.menumaster.catalog;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable; // Important for Redis!

@Entity
@Data
public class Menu implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String restaurantName;
    private String itemName; // e.g., "Butter Chicken"
    private double price;
    private String category; // e.g., "Main Course"
}
package com.example.spring_demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

    /**
     * Primary key with auto-generation strategy.
     * IDENTITY: Uses database auto-increment feature (works with H2, MySQL, PostgreSQL, etc.)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Product name - Required field with max length of 100 characters.
     * nullable = false: Creates a NOT NULL constraint in the database
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Product description - Optional field with TEXT type for longer content.
     * columnDefinition = "TEXT": Creates a TEXT column instead of VARCHAR
     */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /**
     * Product price - Required field.
     * precision = 10: Total number of digits
     * scale = 2: Number of digits after decimal point
     * Example: 12345678.99 (10 digits total, 2 after decimal)
     */
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Stock quantity - Required field with default value.
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    /**
     * Product category - Used for filtering/grouping products.
     */
    @Column(name = "category", length = 50)
    private String category;

    /**
     * SKU (Stock Keeping Unit) - Unique identifier for inventory.
     * unique = true: Creates a UNIQUE constraint in the database
     */
    @Column(name = "sku", unique = true, length = 50)
    private String sku;

    /**
     * Active status - Whether the product is available for sale.
     */
    @Column(name = "active", nullable = false)
    private Boolean active = true;

    /**
     * Created timestamp - Automatically set when entity is first persisted.
     * updatable = false: This field cannot be modified after creation
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Updated timestamp - Automatically set when entity is modified.
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * JPA Lifecycle Callback - Called before entity is first persisted.
     * Sets the createdAt and updatedAt timestamps automatically.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * JPA Lifecycle Callback - Called before entity is updated.
     * Updates the updatedAt timestamp automatically.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}



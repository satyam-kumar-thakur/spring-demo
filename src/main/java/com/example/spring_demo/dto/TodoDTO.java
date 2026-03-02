package com.example.spring_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * LOMBOK ANNOTATIONS USED:
 * - @Data: Generates getters, setters, toString(), equals(), hashCode()
 * - @NoArgsConstructor: Generates a no-args constructor
 * - @AllArgsConstructor: Generates a constructor with all fields
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoDTO {
    
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private String category;
    private String sku;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}



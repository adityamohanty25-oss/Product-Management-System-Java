package com.example.productmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required.")
    @Size(max = 100, message = "Name must be 100 characters or fewer.")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Category is required.")
    @Size(max = 100, message = "Category must be 100 characters or fewer.")
    @Column(nullable = false, length = 100)
    private String category;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero.")
    @Digits(integer = 8, fraction = 2, message = "Use up to 8 whole digits and 2 decimal places.")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Quantity is required.")
    @Min(value = 0, message = "Quantity cannot be negative.")
    @Column(nullable = false)
    private Integer quantity = 0;

    @Size(max = 500, message = "Description must be 500 characters or fewer.")
    @Column(length = 500)
    private String description;

    public Product() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

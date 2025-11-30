package ua.hillel.hw41.hw41springboot.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private Long id;
    private BigDecimal totalCost;
    private List<Product> products = new ArrayList<>();
    private LocalDateTime createdAt;

    public Order() {
    }

    public Order(Long id, BigDecimal totalCost, List<Product> products, LocalDateTime createdAt) {
        this.id = id;
        this.totalCost = totalCost;
        if (products != null) {
            this.products = products;
        }
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", totalCost=" + totalCost +
                ", products=" + products +
                ", createdAt=" + createdAt +
                '}';
    }
}
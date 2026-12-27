// Main explanations are in "User.java" file, read that first

package com.example.ecommerce.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Kyuki multiple "orders" book ho sakte hai ek user ke dwara
    @ManyToOne
    // `@JoinColumn` database table (orders) ke andar actual
    // Foreign Key column ko configure karta hai:
    // `name = "user_id"` : MySQL ki orders table mein column ka naam
    // "user_id" rakhta hai (jo users table ki "id" column ko point karega)
    // `nullable = false` : Database level par `NOT NULL` constraint lagata hai
    // yaani koi bhi order bina user ke save nahi ho sakta.
    @JoinColumn(name = "user_id", nullable = false)
    // "User" yaha class datatype ke tarah use ho raha hai
    // aur "user " yaha reference variable hai, jo ek "User"
    // class ke object ko hold karega
    private User user;

    private double totalAmount;

    private String status; // Example: PLACED

    private LocalDateTime orderDate;

    // Empty Constructor `public Order() {}`: Yeh Hibernate/JPA ke liye zaroori hai.
    // Jab database se data fetch hota hai, toh Hibernate pehle iss empty constructor
    // se ek khaali object banata hai aur phir reflection/setters ke through usmein
    // values bharta hai
    public Order() {
        // Empty constructor
    }

    public Order(User user, double totalAmount, String status, LocalDateTime orderDate) {
        this.user = user;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
    }

    // Getters and Setters methods
    // because all values are private
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
}
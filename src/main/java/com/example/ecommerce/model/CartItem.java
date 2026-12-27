// Main explanations are in "User.java" file, read that first

package com.example.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Kyuki multiple `CartItems` add ho sakte hai ek user ke dwara
    @ManyToOne
    // `@JoinColumn` database table (cart_items) ke andar actual
    // Foreign Key column ko configure karta hai:
    // `name = "user_id"` : MySQL ki `cart_items` table mein column ka naam
    // "user_id" rakhta hai (jo users table ki "id" column ko point karega)
    // `nullable = false` : Database level par `NOT NULL` constraint lagata hai
    // yaani koi bhi `cart item` bina user ke save nahi ho sakta.
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Kyuki multiple `product` add ho sakte hai ek user ke dwara
    @ManyToOne
    // same as above bss `cart item` ke jagah pe yaha `product` hai
    @JoinColumn(name = "product_id", nullable = false)
    // "Product" class yaha datatype ke tarah use ho raha hai
    private Product product;

    private int quantity;

    // Empty Constructor `public CartItem() {}`: Yeh Hibernate/JPA ke liye zaroori hai.
    // Jab database se data fetch hota hai, toh Hibernate pehle iss empty constructor
    // se ek khaali object banata hai aur phir reflection/setters ke through usmein
    // values bharta hai
    public CartItem() {
        // Empty constructor
    }

    public CartItem(User user, Product product, int quantity) {
        this.user = user;
        this.product = product;
        this.quantity = quantity;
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

    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
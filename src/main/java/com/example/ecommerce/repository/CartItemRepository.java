package com.example.ecommerce.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.CartItem;

// "CartItemRepository" ek interface hai joh JpaRepository 
// se properties inherit karta hai
// `JpaRepository<CartItem, Long>` → "cart_items" table ke 
// CRUD operations handle karta hai.
// Doosra type ("Long"): Us entity ki Primary Key (id) ka data type hai.
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    // SQL query: SELECT * FROM cart_items WHERE user_id = ?;
    // Ek particular User ke cart ke saare items select karta hai by userid
    List<CartItem> findByUserId(Long userId);

    // SQL query: SELECT * FROM cart_items WHERE user_id = ? AND product_id = ?;
    // Check karta hai ki kya us user ke cart mein woh product pehle se added hai
    //(taaki duplicate row banane ke bajaye sirf quantity badhayi ja sake).
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);

    // SQL query: DELETE FROM cart_items WHERE user_id = ?;
    // Checkout/order place hone ke baad us user ka poora cart ek hi query mein clear karta hai
    // (isliye `OrderService.placeOrder()` par `@Transactional` lagana zaroori hota hai).
    void deleteByUserId(Long userId);
}

/*
Jab built-in methods ke alawa custom search chahiye hoti hai, toh aap sirf method ka naam
Spring naming rules ke hisaab se likh dete hain — Spring us naam ko tod kar khud SQL query
bana leta hai
*/
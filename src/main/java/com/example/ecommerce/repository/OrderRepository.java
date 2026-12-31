package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.Order;

// "OrderRepository" ek interface hai joh JpaRepository se 
// properties inherit karta hai
// `JpaRepository<Order, Long>` → "orders" table ke CRUD 
// operations handle karta hai.
// Doosra type ("Long"): Us entity ki Primary Key (id) ka data type hai.
public interface OrderRepository extends JpaRepository<Order, Long> {
    // SQL query : SELECT * FROM orders WHERE user_id = ?;
    // Foreign key (`user_id`) ke basis par kisi specific user ke saare
    // orders `List<Order>` mein laata hai.
    List<Order> findByUserId(Long userId);
}

/*
Jab built-in methods ke alawa custom search chahiye hoti hai, toh aap sirf method ka naam
Spring naming rules ke hisaab se likh dete hain — Spring us naam ko tod kar khud SQL query
bana leta hai
*/
package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// "ProductRepository" ek interface hai joh JpaRepository se properties inherit karta hai
// `JpaRepository<Product, Long>` → "products" table ke CRUD operations handle karta hai.
public interface ProductRepository extends JpaRepository<Product, Long> {

    //  SQL query: SELECT * FROM products WHERE LOWER(name) LIKE LOWER('%name%');
    // Containing = Searches even partial matches,
    // IgnoreCase = Ignores uppercase/lowercase
    List<Product> findByNameContainingIgnoreCase(String name);

    // SQL query: SELECT * FROM products WHERE LOWER(category) = LOWER(?);
    List<Product> findByCategoryIgnoreCase(String category);

    // SQL query: SELECT * FROM products WHERE price BETWEEN ? AND ?;
    List<Product> findByPriceBetween(double minPrice, double maxPrice);
}

/*
Jab built-in methods ke alawa custom search chahiye hoti hai, toh aap sirf method ka naam
Spring naming rules ke hisaab se likh dete hain — Spring us naam ko tod kar khud SQL query
bana leta hai
*/


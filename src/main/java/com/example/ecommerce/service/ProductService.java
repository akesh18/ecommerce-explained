package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service: Spring ko batata hai ki is class ko ek Spring Bean ki tarah
// register karo (ApplicationContext mein manage karne ke liye).
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Adds new product
    // Seedha `productRepository.save(product)` call karta hai. Kyunki naye
    // product ka id null hota hai, Hibernate SQL INSERT INTO products ... chalata hai.
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Reads all products
    // "findAll()" database se saare products fetch karke `List<Product>`
    // return karta hai (SELECT * FROM products)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Read single product
    // "findById(id)" ek Optional<Product> deta hai. Record milne par Product
    // return hota hai, warna ".orElseThrow()" RuntimeException throw karta hai
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    // Update Product details
    // Pehle "getProductById(id)" se database ka existing product fetch karta hai.
    // Uske saare fields (name, description, category, price, stock, imageUrl) naye
    // "updatedDetails" se overwrite karta hai.
    // End mein "save(existing)" call karta hai — kyunki id already exist karti hai,
    // Hibernate SQL UPDATE chalata hai.
    public Product updateProduct(Long id, Product updatedDetails) {
        Product existing = getProductById(id);
        existing.setName(updatedDetails.getName());
        existing.setDescription(updatedDetails.getDescription());
        existing.setCategory(updatedDetails.getCategory());
        existing.setPrice(updatedDetails.getPrice());
        existing.setStock(updatedDetails.getStock());
        existing.setImageUrl(updatedDetails.getImageUrl());
        return productRepository.save(existing);
    }

    // Delete:
    // Primary Key (id) ke base par `DELETE FROM products WHERE id = ?` execute karta hai
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Partial match aur case-insensitive search karta hai (WHERE LOWER(name)
    // LIKE LOWER('%name%')). Example: "pho" search karne par "iPhone" aur
    // "Phone Case" dono mil jayenge
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // Exact category match karta hai, lekin uppercase/lowercase ignore karke
    // ("electronics" aur "Electronics" dono chalenge).
    public List<Product> searchByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    // Do prices ke beech ke saare products laata hai
    // (WHERE price BETWEEN minPrice AND maxPrice)
    public List<Product> searchByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }
}
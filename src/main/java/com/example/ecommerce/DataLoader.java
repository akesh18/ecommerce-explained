// Jab database empty ho tab yeh file uss database mein yaha 
// written sample data insert kar dega 

package com.example.ecommerce;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        // Sirf tabhi add karein jab table empty ho (taaki app restart par duplicate na bane)
        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    new Product(
                            "Wireless Mouse",
                            "Ergonomic 2.4GHz wireless mouse with silent clicks",
                            "Electronics",
                            799.0,
                            25,
                            "https://via.placeholder.com/200x140?text=Mouse"
                    ),
                    new Product(
                            "Mechanical Keyboard",
                            "Compact RGB keyboard with blue switches",
                            "Electronics",
                            2499.0,
                            15,
                            "https://via.placeholder.com/200x140?text=Keyboard"
                    ),
                    new Product(
                            "Cotton T-Shirt",
                            "100% pure cotton casual round-neck t-shirt",
                            "Clothing",
                            599.0,
                            50,
                            "https://via.placeholder.com/200x140?text=T-Shirt"
                    ),
                    new Product(
                            "Java Programming Book",
                            "Complete guide to Core Java and Spring Boot",
                            "Books",
                            899.0,
                            30,
                            "https://via.placeholder.com/200x140?text=Java+Book"
                    )
            ));
            System.out.println("Sample products loaded into MySQL!");
        }
    }
}
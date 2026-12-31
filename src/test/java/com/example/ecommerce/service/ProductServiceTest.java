package com.example.ecommerce.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;

// Spring Boot aur MySQL start kiye bina sirf Mockito ke saath fast test chalane ke liye
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    // @Mock: Fake repository banata hai taaki asli database hit na ho
    @Mock
    private ProductRepository productRepository;

    // @InjectMocks: Asli ProductService banata hai aur uske andar fake 
    // repository daal deta hai
    @InjectMocks
    private ProductService productService;

    // Yeh JUnit 5 ko batata hai ki testGetOrderHistory() koi normal 
    // Java method nahi, balki ek runnable test case hai.
    @Test
    void testAddProduct() {
        // 1. Arrange: Test karne ke liye ek dummy product banaya
        Product p = new Product();
        p.setName("Phone");

        // Fake repository ko bataya: jab save(p) call ho, toh wahi 'p' wapas return kar dena
        when(productRepository.save(p)).thenReturn(p);

        // 2. Act: Asli service method ko call kiya
        Product result = productService.addProduct(p);

        // 3. Assert: Check kiya ki wapas mile product ka naam "Phone" hi hai ya nahi
        assertEquals("Phone", result.getName());
    }
}
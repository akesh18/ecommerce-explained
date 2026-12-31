package com.example.ecommerce.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CartItemRepository;

// Bina server start kiye fast unit testing ke liye
@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    // Yeh CartItemRepository ka ek fake (dummy) object bana deta hai.
    @Mock
    private CartItemRepository cartItemRepository;

    // Yeh CartService ka real object banata hai, aur uske constructor ke 
    // andar upar wala @Mock (cartItemRepository) automatically inject kar deta hai
    @InjectMocks
    private CartService cartService;

    // Yeh JUnit 5 ko batata hai ki testCalculateTotal() koi normal 
    // Java method nahi, balki ek runnable test case hai.
    @Test
    void testCalculateTotal() {
        // 1. Arrange: Ek dummy product banaya jiska price 500 hai
        Product p = new Product();
        p.setPrice(500.0);

        // CartItem banaya: quantity 2 (total = 500 * 2 = 1000 hona chahiye)
        CartItem item = new CartItem(new User(), p, 2);

        // Fake repository ko bataya: user 1 ke cart items maangne 
        // par yeh list return karna
        when(cartItemRepository.findByUserId(1L)).thenReturn(List.of(item));

        // 2. Act: Service ka calculateTotal method call kiya
        double total = cartService.calculateTotal(1L);

        // 3. Assert: Check kiya ki total 1000.0 hi aaya ya nahi
        assertEquals(1000.0, total);
    }
}
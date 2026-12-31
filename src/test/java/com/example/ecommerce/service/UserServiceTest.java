package com.example.ecommerce.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;

// Mockito ko JUnit 5 ke saath activate karta hai
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    // Fake UserRepository banata hai joh asli MySQL table 
    // se connect nahi hoga
    @Mock
    private UserRepository userRepository;

    // Asli UserService jismein upar wala fake repository inject hoga
    @InjectMocks
    private UserService userService;

    // Yeh JUnit 5 ko batata hai ki testGetUserById()  koi normal 
    // Java method nahi, balki ek runnable test case hai.
    @Test
    void testGetUserById() {
        // 1. Arrange: Ek dummy user banaya
        User u = new User();
        u.setId(1L);
        u.setName("Akesh");

        // Fake behavior set kiya: jab ID 1 dhundhein, toh yeh dummy user 
        // Optional mein return karo
        when(userRepository.findById(1L)).thenReturn(Optional.of(u));

        // 2. Act: Service ka asli method call kiya
        User result = userService.getUserById(1L);

        // 3. Assert: Verify kiya ki sahi user ("Akesh") mila ya nahi
        assertEquals("Akesh", result.getName());
    }
}
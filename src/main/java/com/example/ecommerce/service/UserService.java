package com.example.ecommerce.service;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service: Spring ko batata hai ki is class ko ek Spring Bean ki tarah
// register karo (ApplicationContext mein manage karne ke liye).
@Service
public class UserService {

    // Constructor Injection: UserRepository aur PasswordEncoder (BCrypt) dono
    // Spring Boot khud inject karta hai. "final" ensures immutability.
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create with Validation + BCrypt Hashing:
    // Duplicate email check ke baad password ko save karne se pehle hash
    // kar diya jaata hai taaki DB mein plain text password store na ho.
    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // Authentication Check (with BCrypt):
    // "findByEmail()" se user fetch hota hai, phir "passwordEncoder.matches()"
    // plain password ko DB wale hashed password ke saath compare karta hai.
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }
        return user;
    }

    // Read All:
    // "findAll()" database se saari rows fetch karke List<User> ke form mein
    // return karta hai (SQL SELECT * FROM users)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Read Single Record:
    // "findById(id)" Primary Key ke base par record dhoondhta hai aur
    // Optional<User> deta hai. ".orElseThrow()" null-safety ensure karta hai.
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Selective Update + BCrypt Hashing:
    // Agar naya password bheja gaya hai (non-null aur non-blank), toh use bhi
    // hash karke hi save kiya jaata hai.
    public User updateUser(Long id, User updatedDetails) {
        User existing = getUserById(id);
        existing.setName(updatedDetails.getName());
        existing.setAddress(updatedDetails.getAddress());
        if (updatedDetails.getPassword() != null && !updatedDetails.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(updatedDetails.getPassword()));
        }
        return userRepository.save(existing);
    }

    // Delete:
    // "deleteById(id)" Primary Key ke basis par SQL DELETE query execute karta hai
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
package com.example.ecommerce.service;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service: Spring ko batata hai ki is class ko ek Spring Bean ki tarah
// register karo (ApplicationContext mein manage karne ke liye).
@Service
public class UserService {

    // Isse Constructor Injection kehte hain. Spring Boot khud UserRepository ka
    // implementation object inject karta hai, jisse aap bina "new" keyword ke database
    // operations call kar paate hain. "final" ensures immutability (object baad mein
    // change ya null nahi hoga)
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create with Validation:
    // "findByEmail()" ek Optional<User> return karta hai. ".isPresent()" se duplicate
    // email check hota hai. Agar record exist karta hai toh RuntimeException throw
    // hota hai, warna `save(user)` Hibernate ke through SQL INSERT query chalata hai.
    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }
        return userRepository.save(user);
    }

    // Authentication Check:
    // "findByEmail()" se record fetch hota hai, na milne par ".orElseThrow()"
    // exception throw karta hai. Uske baad "String.equals()" se password match
    // hota hai (real apps mein password hashing/BCrypt use hota hai).
    // Match hone par User entity return hoti hai.
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        if (!user.getPassword().equals(password)) {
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
    // Optional<User> deta hai. ".orElseThrow()" null-safety ensure karta
    // hai record nahi mila toh seedha exception
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Selective Update:
    // Pehle "getUserById(id)" se existing entity fetch hoti hai (Hibernate persistence
    // context mein). Sirf "name" aur "address" overwrite hote hain (email immutable
    // rehta hai). Password par null aur `isBlank()` check lagta hai taaki empty value
    // se purana password overwrite na ho. End mein save(existing) SQL UPDATE chalata hai
    // (kyunki entity ke paas already ek id hai).
    public User updateUser(Long id, User updatedDetails) {
        User existing = getUserById(id);
        existing.setName(updatedDetails.getName());
        existing.setAddress(updatedDetails.getAddress());
        if (updatedDetails.getPassword() != null && !updatedDetails.getPassword().isBlank()) {
            existing.setPassword(updatedDetails.getPassword());
        }
        return userRepository.save(existing);
    }

    // Delete:
    // "deleteById(id)" Primary Key ke basis par SQL DELETE query execute karta hai
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
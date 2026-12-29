package com.example.ecommerce.controller;

import com.example.ecommerce.model.User;
import com.example.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


// @RestController: Spring ko batata hai ki yeh class REST API handle
// karegi aur jo bhi methods return karenge, woh seedha JSON/text
// bankar HTTP response mein jayega (HTML page nahi).
@RestController
// Is class ke saare endpoints /api/users se start honge
// (e.g., /api/users/register, /api/users/login)
@RequestMapping("/api/users")
// CORS (Cross-Origin Resource Sharing) allow karta hai taaki kisi bhi
// frontend URL/port se is API ko call kiya ja sake aur browser block na kare
@CrossOrigin(origins = "*")

public class UserController {
    // Dependency Injection (Constructor Injection)
    // Yahan hum `new UserService()` nahi likhte. Spring Boot khud UserService
    // ka object (Bean) banakar is constructor ke through inject kar deta hai.
    // `final` lagane se guarantee rehti hai ki `userService` kabhi null nahi hoga
    // aur baad mein change nahi ho sakta.
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Registering a new user
    // Explained in "UserController.md"
    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    // Login user
    // Explained in "UserController.md"
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        return ResponseEntity.ok(userService.login(email, password));
    }

    // Admin Login (Hardcoded credentials)
    // Explained in "UserController.md"
    @PostMapping("/admin/login")
    public ResponseEntity<Map<String, String>> adminLogin(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        if ("admin".equals(username) && "adminpass".equals(password)) {
            // when admin credentials are correct
            return ResponseEntity.ok(Map.of(
                    "username", "admin",
                    "role", "ADMIN",
                    "message", "Admin login successful"
            ));
        } else {
            // when admin credentials are incorrect
            //  401 Unauthorized HTTP status code means that a request was rejected because
            //  it lacks valid authentication credentials for the requested resource
            return ResponseEntity.status(401).body(Map.of(
                    "message", "Invalid admin username or password"
            ));
        }
    }

    // Logout (simple stateless confirmation for basic UI)
    // Explained in "UserController.md"
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logged out successfully");
    }

    // To get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // To get user by user id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // To update user profile by user id
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // To delete user account by user id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}


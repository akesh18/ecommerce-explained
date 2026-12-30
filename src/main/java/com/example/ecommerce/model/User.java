package com.example.ecommerce.model;

// JPA (Java Persistence API) ke annotations laata hai jo Java class
// ko MySQL table se jodte hain (@Entity, @Table, @Id, @Column, etc.)
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// `@Entity` Spring Data JPA/Hibernate ko batata hai ki "User" normal Java
// class nahi hai, balki ek database table ko represent karti hai. Iska
// har ek object database table ka ek row banega
@Entity

// Database mein banane wali table ka naam users set karta hai.
// Agar yeh na likhein toh Hibernate class ke naam (user) se
// table banane ki koshish karta hai, jo SQL mein kai baar
// reserved keyword hone ki wajah se error de sakta hai
@Table(name = "users")
public class User {

    // Batata hai ki `id` column "users" table ki Primary Key hai
    @Id
    // MySQL ko bolta hai ki har naye user ke liye id khud auto-increment
    // (1, 2, 3...) kare — aapko code mein manually id set nahi karni padegi
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ensure karta hai ki name null, empty (""), ya sirf spaces ("   ") na ho.
    // Agar koi blank name bhejta hai, toh validation fail ho jayegi aur
    // "Name is required" message milega (yeh tab trigger hota hai jab
    // Controller mein @Valid laga ho)
    @NotBlank(message = "Name is required")
    private String name;

    // Vaild email nahi hua toh given message aayega
    @Email(message = "Valid email is required")
    @NotBlank(message = "Email is required")
    // Har email unique hona chahiye
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    private String address;

    // Empty Constructor `public User() {}`: Yeh Hibernate/JPA ke liye zaroori hai.
    // Jab database se data fetch hota hai, toh Hibernate pehle iss empty constructor
    // se ek User class ka khaali object banata hai aur phir reflection/setters ke
    // through usmein values bharta hai
    public User() {
        // Empty constructor
    }

    // suvidha ke liye hai, taaki agar code mein kahin new user
    // banana ho toh seedhe `new` keyword use karke ban jaaye
    public User(String name, String email, String password, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    // Getters and Setters methods because all fields are private
    // Spring Boot (Jackson library ke through) inhi ka use karke
    // incoming JSON ko Java object mein badalta hai (setters se)
    // aur outgoing Java object ko JSON mein (getters se)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
}
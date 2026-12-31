package com.example.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.User;

// "UserRepository" ek interface hai joh JpaRepository se 
// properties inherit karta hai
// `JpaRepository<User, Long>` → "users" table ke CRUD 
// operations handle karta hai.
// Doosra type ("Long"): Us entity ki Primary Key (id) ka data type hai.
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}

/*
  `Optional<User> findByEmail(String email);`
  SQL query : SELECT * FROM users WHERE email = ?;
  Return Type (`Optional<User>`): Kyunki email unique hai, max 1 user hi milega
  ya koi nahi (`Optional` null-safety deta hai, jisse `isPresent()` aur `orElseThrow()`
  use kar paate hain).

Jab built-in methods ke alawa custom search chahiye hoti hai, toh aap sirf method ka naam
Spring naming rules ke hisaab se likh dete hain — Spring us naam ko tod kar khud SQL query
bana leta hai
 */
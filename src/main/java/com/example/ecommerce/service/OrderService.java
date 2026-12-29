/* OrderService.java aapke app ki Order Service Layer hai. Yeh UserService, CartService,
aur OrderRepository teeno ko ek saath coordinate karke checkout (order place karna) aur
order history dikhane ka kaam karti hai */

package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

// @Service: Spring ko batata hai ki is class ko ek Spring Bean ki tarah
// register karo (ApplicationContext mein manage karne ke liye).
@Service
public class OrderService {
    // Constructor Injection (3 dependencies):
    // OrderService ko akela kaam nahi karna hai, isse:
    // UserService chahiye (user fetch karne ke liye)
    // CartService chahiye (cart items lane, total calculate karne,
    // aur cart clear karne ke liye)
    // OrderRepository chahiye (order database mein save/fetch karne ke liye)
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final UserService userService;

    public OrderService(OrderRepository orderRepository,
                        CartService cartService,
                        UserService userService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.userService = userService;
    }

    // @Transactional ka matlab (All-or-Nothing):
    // Is method ke andar do main database operations ho rahe hain:
    // orderRepository.save(order) aur cartService.clearCart(userId).
    // Agar order save hone ke baad "clearCart()" mein koi error aa jaye, toh
    // `@Transactional` automatically rollback kar dega — yani database ko purani
    // state mein wapas le aayega taaki aisa na ho ki order bhi ban gaya aur cart
    // bhi khali nahi hua.
    @Transactional
    public Order placeOrder(Long userId) {
        // Check karta hai ki user exist karta hai ya nahi;
        // agar nahi hai toh exception throw hoga
        User user = userService.getUserById(userId);
        // Us user ke cart ke saare items fetch karta hai
        List<CartItem> cartItems = cartService.getCartItems(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty! Add items before placing an order.");
        }

        // Saare cart items ke price × quantity ka total nikaalta hai
        double totalAmount = cartService.calculateTotal(userId);
        Order order = new Order(user, totalAmount, "PLACED", LocalDateTime.now());
        Order savedOrder = orderRepository.save(order);

        // Order place hone ke baad cart khali kar dein
        cartService.clearCart(userId);

        return savedOrder;
    }

    // Yeh OrderRepository ka derived query method `findByUserId(userId)` call karta hai.
    // Behind-the-scenes SQL query chalti hai: `SELECT * FROM orders WHERE user_id = ?`
    // aur us user ke saare past orders ki List<Order> return hoti hai.
    public List<Order> getOrderHistory(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
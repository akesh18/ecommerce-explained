// Aapke app ki Cart Service Layer hai. Yeh user ke shopping cart ke saare operations
// (item add karna, quantity update karna, total nikaalna, remove aur clear karna)
// handle karti hai.
package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service: Spring ko batata hai ki is class ko ek Spring Bean ki tarah
// register karo (ApplicationContext mein manage karne ke liye).
@Service
public class CartService {
    // Constructor Injection (3 dependencies):
    // CartItemRepository → cart_items table par CRUD operations chalane ke liye
    // UserService → Verify karne ke liye ki userId database mein exist karta hai
    // ProductService → Verify karne ke liye ki productId database mein exist karta hai
    private final CartItemRepository cartItemRepository;
    private final UserService userService;
    private final ProductService productService;

    public CartService(CartItemRepository cartItemRepository,
                       UserService userService,
                       ProductService productService) {
        this.cartItemRepository = cartItemRepository;
        this.userService = userService;
        this.productService = productService;
    }

    public CartItem addToCart(Long userId, Long productId, int quantity) {
        User user = userService.getUserById(userId);
        Product product = productService.getProductById(productId);

        Optional<CartItem> existingItem = cartItemRepository.findByUserIdAndProductId(userId, productId);
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            return cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem(user, product, quantity);
            return cartItemRepository.save(newItem);
        }
    }

    public List<CartItem> getCartItems(Long userId) {
        return cartItemRepository.findByUserId(userId);
    }

    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public double calculateTotal(Long userId) {
        List<CartItem> items = getCartItems(userId);
        return items.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
package com.example.ecommerce.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;

// Mockito extension enable karne ke liye
@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    // Yeh OrderRepository ka ek fake (dummy) object bana deta hai.
    @Mock
    private OrderRepository orderRepository;

    // Yeh OrderService ka real object banata hai, aur uske constructor ke 
    // andar upar wala @Mock (OrderRepository) automatically inject kar deta hai
    @InjectMocks
    private OrderService orderService;

    // Yeh JUnit 5 ko batata hai ki testGetOrderHistory() koi normal 
    // Java method nahi, balki ek runnable test case hai.
    @Test
    void testGetOrderHistory() {
        // 1. Arrange: Ek dummy order banaya jiska status "PLACED" hai
        Order order = new Order();
        order.setStatus("PLACED");

        // Fake repository ko bataya: user 1 ke orders maangne par is 1 
        // order ki list return karna
        when(orderRepository.findByUserId(1L)).thenReturn(List.of(order));

        // 2. Act: Service ka getOrderHistory method call kiya
        List<Order> result = orderService.getOrderHistory(1L);

        // 3. Assert: Check kiya ki list mein exactly 1 order mila ya nahi
        assertEquals(1, result.size());
    }
}
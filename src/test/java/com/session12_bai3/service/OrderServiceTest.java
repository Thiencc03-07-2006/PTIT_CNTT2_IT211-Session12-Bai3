package com.session12_bai3.service;

import com.session12_bai3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> result = orderService.getAllOrders();
        assertFalse(result.isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order result = orderService.getOrderById(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order newOrder = new Order(null, "Le Van C", "Phone", 1, 8000000.0);
        Order result = orderService.addOrder(newOrder);
        assertNotNull(result.getId());
        assertTrue(result.getId() > 0);
    }

    @Test
    void updateOrder_Success() {
        Order update = new Order(null, "Nguyen Thi D", "Tablet", 3, 12000000.0);
        Order result = orderService.updateOrder(1L, update);
        assertEquals("Nguyen Thi D", result.getCustomerName());
        assertEquals("Tablet", result.getProduct());
        assertEquals(3, result.getQuantity());
        assertEquals(12000000.0, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        int sizeTruoc = orderService.getAllOrders().size();
        orderService.deleteOrder(1L);
        int sizeSau = orderService.getAllOrders().size();
        assertEquals(sizeTruoc - 1, sizeSau);
    }
}

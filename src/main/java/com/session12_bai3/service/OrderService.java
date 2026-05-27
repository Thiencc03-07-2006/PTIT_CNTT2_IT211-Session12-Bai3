package com.session12_bai3.service;

import com.session12_bai3.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public OrderService() {
        orders.add(new Order(idCounter.getAndIncrement(), "Nguyen Van A", "Laptop", 1, 15000000.0));
        orders.add(new Order(idCounter.getAndIncrement(), "Tran Thi B", "Mouse", 2, 500000.0));
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Khong tim thay don hang voi id: " + id));
    }

    public Order addOrder(Order order) {
        order.setId(idCounter.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order orderUpdate) {
        Order existing = getOrderById(id);
        existing.setCustomerName(orderUpdate.getCustomerName());
        existing.setProduct(orderUpdate.getProduct());
        existing.setQuantity(orderUpdate.getQuantity());
        existing.setTotalAmount(orderUpdate.getTotalAmount());
        return existing;
    }

    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        orders.remove(existing);
    }
}

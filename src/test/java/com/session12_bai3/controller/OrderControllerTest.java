package com.session12_bai3.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.session12_bai3.model.Order;
import com.session12_bai3.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAll_ShouldReturn200AndJsonArray() throws Exception {
        Order o1 = new Order(1L, "Nguyen Van A", "Laptop", 1, 15000000.0);
        Order o2 = new Order(2L, "Tran Thi B", "Mouse", 2, 500000.0);
        when(orderService.getAllOrders()).thenReturn(List.of(o1, o2));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void getById_Found_ShouldReturn200() throws Exception {
        Order order = new Order(1L, "Nguyen Van A", "Laptop", 1, 15000000.0);
        when(orderService.getOrderById(1L)).thenReturn(order);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getById_NotFound_ShouldReturn404() throws Exception {
        when(orderService.getOrderById(999L)).thenThrow(new RuntimeException("Khong tim thay"));

        mockMvc.perform(get("/api/orders/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_ShouldReturn201AndBodyHasId() throws Exception {
        Order input = new Order(null, "Le Van C", "Phone", 1, 8000000.0);
        Order saved = new Order(3L, "Le Van C", "Phone", 1, 8000000.0);
        when(orderService.addOrder(any(Order.class))).thenReturn(saved);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3));
    }
}

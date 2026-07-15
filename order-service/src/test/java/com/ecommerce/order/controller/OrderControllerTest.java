package com.ecommerce.order.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthCheck_ShouldReturnUpMessage() throws Exception {
        mockMvc.perform(get("/api/v1/orders/health-check"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order Service is Up"));
    }

    @Test
    void getOrderById_WhenNotFound_ShouldReturnStandardizedError() throws Exception {
        mockMvc.perform(get("/api/v1/orders/999"))
                .andExpect(status().isNotFound())
                .andExpect(result -> {
                    String responseString = result.getResponse().getContentAsString(java.nio.charset.StandardCharsets.UTF_8);
                    org.junit.jupiter.api.Assertions.assertTrue(responseString.contains("\"status\":404"));
                    org.junit.jupiter.api.Assertions.assertTrue(responseString.contains("\"error\":\"Not Found\""));
                    org.junit.jupiter.api.Assertions.assertTrue(responseString.contains("\"message\":\"Order với ID 999 không tồn tại trên hệ thống!\""));
                });
    }
}

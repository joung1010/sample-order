package com.app.order.infrastructure.web;

import com.app.order.application.OrderService;
import com.app.order.domain.order.dto.CreateOrderRequest;
import com.app.order.domain.order.dto.OrderResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private OrderService orderService;
    
    @Test
    @DisplayName("주문 생성 API 테스트")
    void 주문생성_API_테스트() throws Exception {
        // Given
        CreateOrderRequest request = CreateOrderRequest.builder()
            .memberNo("MEMBER001")
            .items(List.of(
                new CreateOrderRequest.OrderItemRequest(1L, 2)
            ))
            .memo("테스트 주문")
            .build();
        
        OrderResponse response = OrderResponse.builder()
            .orderId(1L)
            .orderNo("ORD123456789")
            .memberNo("MEMBER001")
            .orderDttm(LocalDateTime.now())
            .orderAmount(new BigDecimal("20000"))
            .build();
        
        when(orderService.createOrder(any(CreateOrderRequest.class))).thenReturn(response);
        
        // When & Then
        mockMvc.perform(post("/api/v1/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.responseCode").value("0000"))
            .andExpect(jsonPath("$.responseMessage").value("success"))
            .andExpect(jsonPath("$.data.orderNo").value("ORD123456789"))
            .andExpect(jsonPath("$.data.memberNo").value("MEMBER001"));
    }
}

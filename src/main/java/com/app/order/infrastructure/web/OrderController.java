package com.app.order.infrastructure.web;

import com.app.order.application.OrderService;
import com.app.order.common.framework.model.InterfaceResponse;
import com.app.order.domain.order.dto.CancelOrderRequest;
import com.app.order.domain.order.dto.CreateOrderRequest;
import com.app.order.domain.order.dto.OrderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 주문 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    
    /**
     * 주문 생성
     */
    @PostMapping
    public ResponseEntity<InterfaceResponse<OrderResponse>> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {
        
        log.info("주문 생성 API 호출 - 회원번호: {}", request.memberNo());
        
        OrderResponse response = orderService.createOrder(request);
        
        return ResponseEntity.ok(InterfaceResponse.<OrderResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 주문 조회
     */
    @GetMapping("/{orderNo}")
    public ResponseEntity<InterfaceResponse<OrderResponse>> getOrder(
            @PathVariable String orderNo) {
        
        log.info("주문 조회 API 호출 - 주문번호: {}", orderNo);
        
        OrderResponse response = orderService.getOrder(orderNo);
        
        return ResponseEntity.ok(InterfaceResponse.<OrderResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 주문 취소
     */
    @PostMapping("/{orderNo}/cancel")
    public ResponseEntity<InterfaceResponse<Void>> cancelOrder(
            @PathVariable String orderNo,
            @Valid @RequestBody CancelOrderRequest request) {
        
        log.info("주문 취소 API 호출 - 주문번호: {}", orderNo);
        
        orderService.cancelOrder(orderNo, request);
        
        return ResponseEntity.ok(InterfaceResponse.<Void>builder()
            .success()
            .build());
    }
}

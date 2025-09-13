package com.app.order.infrastructure.web;

import com.app.order.application.PaymentService;
import com.app.order.common.framework.model.InterfaceResponse;
import com.app.order.domain.payment.dto.PaymentCallbackRequest;
import com.app.order.domain.payment.dto.PaymentResponse;
import com.app.order.domain.payment.dto.ProcessPaymentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 결제 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {
    
    private final PaymentService paymentService;
    
    /**
     * 결제 처리
     */
    @PostMapping
    public ResponseEntity<InterfaceResponse<PaymentResponse>> processPayment(
            @Valid @RequestBody ProcessPaymentRequest request) {
        
        log.info("결제 처리 API 호출 - 주문번호: {}", request.orderNo());
        
        PaymentResponse response = paymentService.processPayment(request);
        
        return ResponseEntity.ok(InterfaceResponse.<PaymentResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 결제 콜백 처리
     */
    @PostMapping("/callback")
    public ResponseEntity<InterfaceResponse<PaymentResponse>> handlePaymentCallback(
            @Valid @RequestBody PaymentCallbackRequest request) {
        
        log.info("결제 콜백 API 호출 - 주문번호: {}", request.orderNo());
        
        PaymentResponse response = paymentService.handlePaymentCallback(request);
        
        return ResponseEntity.ok(InterfaceResponse.<PaymentResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 결제 조회
     */
    @GetMapping("/{paymentNo}")
    public ResponseEntity<InterfaceResponse<PaymentResponse>> getPayment(
            @PathVariable String paymentNo) {
        
        log.info("결제 조회 API 호출 - 결제번호: {}", paymentNo);
        
        PaymentResponse response = paymentService.getPayment(paymentNo);
        
        return ResponseEntity.ok(InterfaceResponse.<PaymentResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 주문별 결제 목록 조회
     */
    @GetMapping("/orders/{orderNo}")
    public ResponseEntity<InterfaceResponse<List<PaymentResponse>>> getPaymentsByOrder(
            @PathVariable String orderNo) {
        
        log.info("주문별 결제 목록 조회 API 호출 - 주문번호: {}", orderNo);
        
        List<PaymentResponse> response = paymentService.getPaymentsByOrder(orderNo);
        
        return ResponseEntity.ok(InterfaceResponse.<List<PaymentResponse>>builder()
            .success(response)
            .build());
    }
}

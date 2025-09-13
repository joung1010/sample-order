package com.app.order.application;

import com.app.order.common.entity.TbOrderPl;
import com.app.order.common.entity.TbProductPlEntity;
import com.app.order.common.enums.OrderStatusCode;
import com.app.order.domain.order.dto.CancelOrderRequest;
import com.app.order.domain.order.dto.CreateOrderRequest;
import com.app.order.domain.order.dto.OrderResponse;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import com.app.order.infrastructure.persistence.OrderRepository;
import com.app.order.infrastructure.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 주문 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    
    /**
     * 주문 생성
     */
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        log.info("주문 생성 시작 - 회원번호: {}", request.memberNo());
        
        try {
            // 주문번호 생성
            String orderNo = generateOrderNo();
            
            // 주문 금액 계산
            BigDecimal orderAmount = calculateOrderAmount(request.items());
            
            // 주문 엔티티 생성
            TbOrderPl order = TbOrderPl.builder()
                .orderNo(orderNo)
                .memberNo(request.memberNo())
                .orderDttm(LocalDateTime.now())
                .orderDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")))
                .orderTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmm")))
                .orderStatus(OrderStatusCode.CREATE.getCode())
                .orderAmount(orderAmount)
                .orderMemo(request.memo())
                .delYn("N")
                .build();
            
            // 재고 확인 및 차감
            for (CreateOrderRequest.OrderItemRequest item : request.items()) {
                TbProductPlEntity product = productRepository.findById(item.productId())
                    .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
                
                if (product.isSoldOut()) {
                    throw CommonResponseCode.PRODUCT_SOLD_OUT.exception();
                }
                
                if (!product.hasEnoughStock(item.quantity())) {
                    throw CommonResponseCode.INSUFFICIENT_STOCK.exception();
                }
                
                // 재고 차감
                product.decreaseStock(item.quantity());
                productRepository.save(product);
            }
            
            // 주문 저장
            TbOrderPl savedOrder = orderRepository.save(order);
            
            log.info("주문 생성 완료 - 주문번호: {}", savedOrder.getOrderNo());
            
            return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .orderNo(savedOrder.getOrderNo())
                .memberNo(savedOrder.getMemberNo())
                .orderDttm(savedOrder.getOrderDttm())
                .orderDate(savedOrder.getOrderDate())
                .orderTime(savedOrder.getOrderTime())
                .orderStatus(OrderStatusCode.fromCode(savedOrder.getOrderStatus()))
                .orderAmount(savedOrder.getOrderAmount())
                .paymentAmount(savedOrder.getPaymentAmount())
                .orderMemo(savedOrder.getOrderMemo())
                .build();
                
        } catch (Exception e) {
            log.error("주문 생성 실패 - 회원번호: {}, 오류: {}", request.memberNo(), e.getMessage(), e);
            throw e;
        }
    }
    
    /**
     * 주문 조회
     */
    public OrderResponse getOrder(String orderNo) {
        TbOrderPl order = orderRepository.findByOrderNo(orderNo)
            .orElseThrow(() -> CommonResponseCode.ORDER_NOT_FOUND.exception());
        
        return OrderResponse.builder()
            .orderId(order.getId())
            .orderNo(order.getOrderNo())
            .memberNo(order.getMemberNo())
            .orderDttm(order.getOrderDttm())
            .orderDate(order.getOrderDate())
            .orderTime(order.getOrderTime())
            .orderStatus(OrderStatusCode.fromCode(order.getOrderStatus()))
            .orderAmount(order.getOrderAmount())
            .paymentAmount(order.getPaymentAmount())
            .orderMemo(order.getOrderMemo())
            .cancelReason(order.getCancelReason())
            .cancelDttm(order.getCancelDttm())
            .build();
    }
    
    /**
     * 주문 취소
     */
    @Transactional
    public void cancelOrder(String orderNo, CancelOrderRequest request) {
        log.info("주문 취소 시작 - 주문번호: {}", orderNo);
        
        TbOrderPl order = orderRepository.findByOrderNo(orderNo)
            .orElseThrow(() -> CommonResponseCode.ORDER_NOT_FOUND.exception());
        
        order.cancel(request.reason());
        orderRepository.save(order);
        
        log.info("주문 취소 완료 - 주문번호: {}", orderNo);
    }
    
    /**
     * 주문번호 생성
     */
    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    /**
     * 주문 금액 계산
     */
    private BigDecimal calculateOrderAmount(List<CreateOrderRequest.OrderItemRequest> items) {
        return items.stream()
            .map(item -> {
                TbProductPlEntity product = productRepository.findById(item.productId())
                    .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
                return product.getPrice().multiply(BigDecimal.valueOf(item.quantity()));
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

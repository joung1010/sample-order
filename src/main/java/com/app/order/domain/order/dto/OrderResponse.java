package com.app.order.domain.order.dto;

import com.app.order.common.enums.OrderStatusCode;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 주문 응답 DTO
 */
@Builder
public record OrderResponse(
    Long orderId,
    String orderNo,
    String memberNo,
    LocalDateTime orderDttm,
    String orderDate,
    String orderTime,
    OrderStatusCode orderStatus,
    BigDecimal orderAmount,
    BigDecimal paymentAmount,
    String orderMemo,
    String cancelReason,
    LocalDateTime cancelDttm,
    List<OrderDetailResponse> orderDetails
) {
    
    /**
     * 주문 상세 응답 DTO
     */
    @Builder
    public record OrderDetailResponse(
        Long orderDetailId,
        Long productId,
        String productCode,
        String productName,
        Long categoryId,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
    ) {}
}

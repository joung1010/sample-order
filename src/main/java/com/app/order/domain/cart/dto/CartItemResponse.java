package com.app.order.domain.cart.dto;

import lombok.Builder;

import java.math.BigDecimal;

/**
 * 장바구니 아이템 응답 DTO
 */
@Builder
public record CartItemResponse(
    Long cartId,
    String memberNo,
    Long productId,
    String productName,
    Integer quantity,
    BigDecimal unitPrice,
    BigDecimal totalPrice,
    boolean selected
) {}

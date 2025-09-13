package com.app.order.domain.product.dto;

import lombok.Builder;

import java.math.BigDecimal;

/**
 * 상품 응답 DTO
 */
@Builder
public record ProductResponse(
    Long productId,
    String productCode,
    String productName,
    String description,
    BigDecimal price,
    Long categoryId,
    Integer stockQuantity,
    boolean soldOut
) {}

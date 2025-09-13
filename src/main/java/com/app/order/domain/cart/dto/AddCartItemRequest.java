package com.app.order.domain.cart.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

/**
 * 장바구니 아이템 추가 요청 DTO
 */
@Builder
public record AddCartItemRequest(
    @NotNull(message = "회원번호는 필수입니다")
    String memberNo,
    
    @NotNull(message = "상품 ID는 필수입니다")
    Long productId,
    
    @NotNull(message = "수량은 필수입니다")
    @Positive(message = "수량은 1 이상이어야 합니다")
    Integer quantity,
    
    @NotNull(message = "단가는 필수입니다")
    BigDecimal unitPrice
) {}

package com.app.order.domain.cart.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

/**
 * 장바구니 아이템 수정 요청 DTO
 */
@Builder
public record UpdateCartItemRequest(
    @NotNull(message = "수량은 필수입니다")
    @Positive(message = "수량은 1 이상이어야 합니다")
    Integer quantity
) {}

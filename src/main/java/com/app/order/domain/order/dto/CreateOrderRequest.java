package com.app.order.domain.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

/**
 * 주문 생성 요청 DTO
 */
@Builder
public record CreateOrderRequest(
    @NotBlank(message = "회원번호는 필수입니다")
    String memberNo,
    
    @NotEmpty(message = "주문 상품은 필수입니다")
    @Valid
    List<OrderItemRequest> items,
    
    String memo
) {
    
    /**
     * 주문 상품 요청 DTO
     */
    @Builder
    public record OrderItemRequest(
        @NotNull(message = "상품 ID는 필수입니다")
        Long productId,
        
        @NotNull(message = "수량은 필수입니다")
        Integer quantity
    ) {}
}

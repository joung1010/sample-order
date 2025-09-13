package com.app.order.domain.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

/**
 * 주문 취소 요청 DTO
 */
@Builder
public record CancelOrderRequest(
    @NotBlank(message = "취소 사유는 필수입니다")
    @Size(max = 500, message = "취소 사유는 500자를 초과할 수 없습니다")
    String reason
) {}

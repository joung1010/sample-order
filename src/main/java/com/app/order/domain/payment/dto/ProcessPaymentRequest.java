package com.app.order.domain.payment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

/**
 * 결제 처리 요청 DTO
 */
@Builder
public record ProcessPaymentRequest(
    @NotBlank(message = "주문번호는 필수입니다")
    String orderNo,
    
    @NotNull(message = "결제금액은 필수입니다")
    @Positive(message = "결제금액은 0보다 커야 합니다")
    BigDecimal paymentAmount,
    
    @NotBlank(message = "PG사는 필수입니다")
    String pgCompany,
    
    String paymentMethod
) {}

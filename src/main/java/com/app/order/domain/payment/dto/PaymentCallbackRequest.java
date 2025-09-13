package com.app.order.domain.payment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

/**
 * 결제 콜백 요청 DTO
 */
@Builder
public record PaymentCallbackRequest(
    @NotBlank(message = "주문번호는 필수입니다")
    String orderNo,
    
    @NotBlank(message = "PG TID는 필수입니다")
    String pgTid,
    
    @NotBlank(message = "응답코드는 필수입니다")
    String responseCode,
    
    String responseMessage,
    
    String paymentMethod
) {}

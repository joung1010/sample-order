package com.app.order.domain.payment.dto;

import com.app.order.common.enums.PaymentResultCode;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 결제 응답 DTO
 */
@Builder
public record PaymentResponse(
    Long paymentId,
    String paymentNo,
    String orderNo,
    BigDecimal paymentAmount,
    PaymentResultCode paymentStatus,
    LocalDateTime paymentDttm,
    String paymentDate,
    String paymentTime,
    String pgCompany,
    String pgTid,
    String pgResponseCode,
    String pgResponseMsg
) {}

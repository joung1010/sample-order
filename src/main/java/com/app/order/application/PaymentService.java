package com.app.order.application;

import com.app.order.common.entity.TbOrderPl;
import com.app.order.common.entity.TbPaymentPm;
import com.app.order.common.enums.PaymentResultCode;
import com.app.order.domain.payment.dto.PaymentCallbackRequest;
import com.app.order.domain.payment.dto.PaymentResponse;
import com.app.order.domain.payment.dto.ProcessPaymentRequest;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import com.app.order.infrastructure.persistence.OrderRepository;
import com.app.order.infrastructure.persistence.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 결제 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService {
    
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    
    /**
     * 결제 처리
     */
    @Transactional
    public PaymentResponse processPayment(ProcessPaymentRequest request) {
        log.info("결제 처리 시작 - 주문번호: {}, 결제금액: {}", request.orderNo(), request.paymentAmount());
        
        try {
            // 주문 조회
            TbOrderPl order = orderRepository.findByOrderNo(request.orderNo())
                .orElseThrow(() -> CommonResponseCode.ORDER_NOT_FOUND.exception());
            
            // 주문 상태 확인
            if (!order.hasStatus(com.app.order.common.enums.OrderStatusCode.WAIT)) {
                throw CommonResponseCode.INVALID_ORDER_STATUS.exception();
            }
            
            // 결제 금액 검증
            if (order.getOrderAmount().compareTo(request.paymentAmount()) != 0) {
                throw CommonResponseCode.PAYMENT_AMOUNT_MISMATCH.exception();
            }
            
            // 결제번호 생성
            String paymentNo = generatePaymentNo();
            
            // 결제 엔티티 생성
            TbPaymentPm payment = TbPaymentPm.builder()
                .orderId(order.getId())
                .paymentNo(paymentNo)
                .paymentAmount(request.paymentAmount())
                .paymentStatus(PaymentResultCode.PENDING.getCode())
                .paymentDttm(LocalDateTime.now())
                .paymentDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")))
                .paymentTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmm")))
                .pgCompany(request.pgCompany())
                .delYn("N")
                .build();
            
            // 결제 저장
            TbPaymentPm savedPayment = paymentRepository.save(payment);
            
            // 주문 상태를 결제 대기로 변경
            order.updateOrderStatus(com.app.order.common.enums.OrderStatusCode.WAIT.getCode());
            orderRepository.save(order);
            
            log.info("결제 처리 완료 - 결제번호: {}", savedPayment.getPaymentNo());
            
            return PaymentResponse.builder()
                .paymentId(savedPayment.getId())
                .paymentNo(savedPayment.getPaymentNo())
                .orderNo(request.orderNo())
                .paymentAmount(savedPayment.getPaymentAmount())
                .paymentStatus(PaymentResultCode.fromCode(savedPayment.getPaymentStatus()))
                .paymentDttm(savedPayment.getPaymentDttm())
                .paymentDate(savedPayment.getPaymentDate())
                .paymentTime(savedPayment.getPaymentTime())
                .pgCompany(savedPayment.getPgCompany())
                .pgTid(savedPayment.getPgTid())
                .pgResponseCode(savedPayment.getPgResponseCode())
                .pgResponseMsg(savedPayment.getPgResponseMsg())
                .build();
                
        } catch (Exception e) {
            log.error("결제 처리 실패 - 주문번호: {}, 오류: {}", request.orderNo(), e.getMessage(), e);
            throw e;
        }
    }
    
    /**
     * 결제 콜백 처리
     */
    @Transactional
    public PaymentResponse handlePaymentCallback(PaymentCallbackRequest request) {
        log.info("결제 콜백 처리 시작 - 주문번호: {}, TID: {}", request.orderNo(), request.pgTid());
        
        try {
            // 주문 조회
            TbOrderPl order = orderRepository.findByOrderNo(request.orderNo())
                .orElseThrow(() -> CommonResponseCode.ORDER_NOT_FOUND.exception());
            
            // 결제 조회
            TbPaymentPm payment = paymentRepository.findFirstByOrderIdOrderByPaymentDttmDesc(order.getId())
                .orElseThrow(() -> CommonResponseCode.PAYMENT_NOT_FOUND.exception());
            
            // 결제 상태 업데이트
            PaymentResultCode resultCode = PaymentResultCode.fromCode(request.responseCode());
            payment = payment.toBuilder()
                .paymentStatus(resultCode.getCode())
                .pgTid(request.pgTid())
                .pgResponseCode(request.responseCode())
                .pgResponseMsg(request.responseMessage())
                .build();
            
            TbPaymentPm savedPayment = paymentRepository.save(payment);
            
            // 주문 상태 업데이트
            if (resultCode == PaymentResultCode.SUCCESS) {
                order.completePayment(payment.getPaymentAmount());
            } else {
                order.failPayment();
            }
            orderRepository.save(order);
            
            log.info("결제 콜백 처리 완료 - 결제번호: {}, 상태: {}", 
                savedPayment.getPaymentNo(), resultCode.getDescription());
            
            return PaymentResponse.builder()
                .paymentId(savedPayment.getId())
                .paymentNo(savedPayment.getPaymentNo())
                .orderNo(request.orderNo())
                .paymentAmount(savedPayment.getPaymentAmount())
                .paymentStatus(resultCode)
                .paymentDttm(savedPayment.getPaymentDttm())
                .paymentDate(savedPayment.getPaymentDate())
                .paymentTime(savedPayment.getPaymentTime())
                .pgCompany(savedPayment.getPgCompany())
                .pgTid(savedPayment.getPgTid())
                .pgResponseCode(savedPayment.getPgResponseCode())
                .pgResponseMsg(savedPayment.getPgResponseMsg())
                .build();
                
        } catch (Exception e) {
            log.error("결제 콜백 처리 실패 - 주문번호: {}, 오류: {}", request.orderNo(), e.getMessage(), e);
            throw e;
        }
    }
    
    /**
     * 결제 조회
     */
    public PaymentResponse getPayment(String paymentNo) {
        log.info("결제 조회 - 결제번호: {}", paymentNo);
        
        TbPaymentPm payment = paymentRepository.findByPaymentNo(paymentNo)
            .orElseThrow(() -> CommonResponseCode.PAYMENT_NOT_FOUND.exception());
        
        return PaymentResponse.builder()
            .paymentId(payment.getId())
            .paymentNo(payment.getPaymentNo())
            .orderNo(orderRepository.findById(payment.getOrderId())
                .map(TbOrderPl::getOrderNo)
                .orElse(""))
            .paymentAmount(payment.getPaymentAmount())
            .paymentStatus(PaymentResultCode.fromCode(payment.getPaymentStatus()))
            .paymentDttm(payment.getPaymentDttm())
            .paymentDate(payment.getPaymentDate())
            .paymentTime(payment.getPaymentTime())
            .pgCompany(payment.getPgCompany())
            .pgTid(payment.getPgTid())
            .pgResponseCode(payment.getPgResponseCode())
            .pgResponseMsg(payment.getPgResponseMsg())
            .build();
    }
    
    /**
     * 주문별 결제 목록 조회
     */
    public List<PaymentResponse> getPaymentsByOrder(String orderNo) {
        log.info("주문별 결제 목록 조회 - 주문번호: {}", orderNo);
        
        TbOrderPl order = orderRepository.findByOrderNo(orderNo)
            .orElseThrow(() -> CommonResponseCode.ORDER_NOT_FOUND.exception());
        
        List<TbPaymentPm> payments = paymentRepository.findByOrderId(order.getId());
        
        return payments.stream()
            .map(payment -> PaymentResponse.builder()
                .paymentId(payment.getId())
                .paymentNo(payment.getPaymentNo())
                .orderNo(orderNo)
                .paymentAmount(payment.getPaymentAmount())
                .paymentStatus(PaymentResultCode.fromCode(payment.getPaymentStatus()))
                .paymentDttm(payment.getPaymentDttm())
                .paymentDate(payment.getPaymentDate())
                .paymentTime(payment.getPaymentTime())
                .pgCompany(payment.getPgCompany())
                .pgTid(payment.getPgTid())
                .pgResponseCode(payment.getPgResponseCode())
                .pgResponseMsg(payment.getPgResponseMsg())
                .build())
            .toList();
    }
    
    /**
     * 결제번호 생성
     */
    private String generatePaymentNo() {
        return "PAY" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

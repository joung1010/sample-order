package com.app.order.infrastructure.persistence;

import com.app.order.common.entity.TbPaymentPm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 결제 Repository
 */
@Repository
public interface PaymentRepository extends JpaRepository<TbPaymentPm, Long> {
    
    /**
     * 결제번호로 결제 조회
     */
    Optional<TbPaymentPm> findByPaymentNo(String paymentNo);
    
    /**
     * 주문ID로 결제 목록 조회
     */
    List<TbPaymentPm> findByOrderId(Long orderId);
    
    /**
     * 주문ID로 결제 조회 (최신순)
     */
    Optional<TbPaymentPm> findFirstByOrderIdOrderByPaymentDttmDesc(Long orderId);
    
    /**
     * PG TID로 결제 조회
     */
    Optional<TbPaymentPm> findByPgTid(String pgTid);
}

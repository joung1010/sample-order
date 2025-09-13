package com.app.order.infrastructure.persistence;

import com.app.order.common.entity.TbOrderPl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 주문 Repository
 */
@Repository
public interface OrderRepository extends JpaRepository<TbOrderPl, Long> {
    
    /**
     * 주문번호로 주문 조회
     */
    Optional<TbOrderPl> findByOrderNo(String orderNo);
    
    /**
     * 회원번호로 주문 목록 조회
     */
    // List<TbOrderPl> findByMemberNoOrderByOrderDttmDesc(String memberNo);
}

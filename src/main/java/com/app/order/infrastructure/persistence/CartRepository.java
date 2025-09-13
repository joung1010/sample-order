package com.app.order.infrastructure.persistence;

import com.app.order.common.entity.TbCartPlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 장바구니 Repository
 */
@Repository
public interface CartRepository extends JpaRepository<TbCartPlEntity, Long> {
    
    /**
     * 회원번호로 장바구니 목록 조회
     */
    List<TbCartPlEntity> findByMemberNo(String memberNo);
    
    /**
     * 회원번호와 상품ID로 장바구니 아이템 조회
     */
    Optional<TbCartPlEntity> findByMemberNoAndProductId(String memberNo, Long productId);
    
    /**
     * 회원번호로 선택된 장바구니 아이템 조회
     */
    List<TbCartPlEntity> findByMemberNoAndIsSelectedYn(String memberNo, String isSelectedYn);
}

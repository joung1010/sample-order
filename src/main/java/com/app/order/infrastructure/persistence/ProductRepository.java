package com.app.order.infrastructure.persistence;

import com.app.order.common.entity.TbProductPlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 상품 Repository
 */
@Repository
public interface ProductRepository extends JpaRepository<TbProductPlEntity, Long> {
    
    /**
     * 상품코드로 상품 조회
     */
    Optional<TbProductPlEntity> findByProductCode(String productCode);
    
    /**
     * 상품명으로 상품 조회
     */
    // List<TbProductPlEntity> findByProductNameContaining(String productName);
}

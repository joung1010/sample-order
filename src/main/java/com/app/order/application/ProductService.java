package com.app.order.application;

import com.app.order.common.entity.TbProductPlEntity;
import com.app.order.domain.product.dto.ProductResponse;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import com.app.order.infrastructure.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 상품 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    
    private final ProductRepository productRepository;
    
    /**
     * 상품 조회
     */
    public ProductResponse getProduct(Long productId) {
        log.info("상품 조회 - 상품ID: {}", productId);
        
        TbProductPlEntity product = productRepository.findById(productId)
            .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
        
        return ProductResponse.builder()
            .productId(product.getId())
            .productCode(product.getProductCode())
            .productName(product.getProductName())
            .description(product.getDescription())
            .price(product.getPrice())
            .categoryId(product.getCategoryId())
            .stockQuantity(product.getStockQuantity())
            .soldOut(product.isSoldOut())
            .build();
    }
    
    /**
     * 상품코드로 상품 조회
     */
    public ProductResponse getProductByCode(String productCode) {
        log.info("상품코드로 상품 조회 - 상품코드: {}", productCode);
        
        TbProductPlEntity product = productRepository.findByProductCode(productCode)
            .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
        
        return ProductResponse.builder()
            .productId(product.getId())
            .productCode(product.getProductCode())
            .productName(product.getProductName())
            .description(product.getDescription())
            .price(product.getPrice())
            .categoryId(product.getCategoryId())
            .stockQuantity(product.getStockQuantity())
            .soldOut(product.isSoldOut())
            .build();
    }
    
    /**
     * 상품 재고 업데이트
     */
    @Transactional
    public ProductResponse updateStock(Long productId, Integer quantity) {
        log.info("상품 재고 업데이트 - 상품ID: {}, 수량: {}", productId, quantity);
        
        TbProductPlEntity product = productRepository.findById(productId)
            .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
        
        if (quantity < 0) {
            product.decreaseStock(Math.abs(quantity));
        } else {
            product.increaseStock(quantity);
        }
        
        TbProductPlEntity savedProduct = productRepository.save(product);
        
        log.info("상품 재고 업데이트 완료 - 상품ID: {}, 재고수량: {}", 
            savedProduct.getId(), savedProduct.getStockQuantity());
        
        return ProductResponse.builder()
            .productId(savedProduct.getId())
            .productCode(savedProduct.getProductCode())
            .productName(savedProduct.getProductName())
            .description(savedProduct.getDescription())
            .price(savedProduct.getPrice())
            .categoryId(savedProduct.getCategoryId())
            .stockQuantity(savedProduct.getStockQuantity())
            .soldOut(savedProduct.isSoldOut())
            .build();
    }
    
    /**
     * 상품 품절 처리
     */
    @Transactional
    public ProductResponse setSoldOut(Long productId) {
        log.info("상품 품절 처리 - 상품ID: {}", productId);
        
        TbProductPlEntity product = productRepository.findById(productId)
            .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
        
        product.updateSoldoutYn("Y");
        TbProductPlEntity savedProduct = productRepository.save(product);
        
        log.info("상품 품절 처리 완료 - 상품ID: {}", savedProduct.getId());
        
        return ProductResponse.builder()
            .productId(savedProduct.getId())
            .productCode(savedProduct.getProductCode())
            .productName(savedProduct.getProductName())
            .description(savedProduct.getDescription())
            .price(savedProduct.getPrice())
            .categoryId(savedProduct.getCategoryId())
            .stockQuantity(savedProduct.getStockQuantity())
            .soldOut(savedProduct.isSoldOut())
            .build();
    }
}

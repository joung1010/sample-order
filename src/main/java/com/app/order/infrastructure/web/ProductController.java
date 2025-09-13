package com.app.order.infrastructure.web;

import com.app.order.application.ProductService;
import com.app.order.common.framework.model.InterfaceResponse;
import com.app.order.domain.product.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 상품 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    /**
     * 상품 조회
     */
    @GetMapping("/{productId}")
    public ResponseEntity<InterfaceResponse<ProductResponse>> getProduct(
            @PathVariable Long productId) {
        
        log.info("상품 조회 API 호출 - 상품ID: {}", productId);
        
        ProductResponse response = productService.getProduct(productId);
        
        return ResponseEntity.ok(InterfaceResponse.<ProductResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 상품코드로 상품 조회
     */
    @GetMapping("/code/{productCode}")
    public ResponseEntity<InterfaceResponse<ProductResponse>> getProductByCode(
            @PathVariable String productCode) {
        
        log.info("상품코드로 상품 조회 API 호출 - 상품코드: {}", productCode);
        
        ProductResponse response = productService.getProductByCode(productCode);
        
        return ResponseEntity.ok(InterfaceResponse.<ProductResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 상품 재고 업데이트
     */
    @PutMapping("/{productId}/stock")
    public ResponseEntity<InterfaceResponse<ProductResponse>> updateStock(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {
        
        log.info("상품 재고 업데이트 API 호출 - 상품ID: {}, 수량: {}", productId, quantity);
        
        ProductResponse response = productService.updateStock(productId, quantity);
        
        return ResponseEntity.ok(InterfaceResponse.<ProductResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 상품 품절 처리
     */
    @PutMapping("/{productId}/soldout")
    public ResponseEntity<InterfaceResponse<ProductResponse>> setSoldOut(
            @PathVariable Long productId) {
        
        log.info("상품 품절 처리 API 호출 - 상품ID: {}", productId);
        
        ProductResponse response = productService.setSoldOut(productId);
        
        return ResponseEntity.ok(InterfaceResponse.<ProductResponse>builder()
            .success(response)
            .build());
    }
}

package com.app.order.infrastructure.web;

import com.app.order.application.CartService;
import com.app.order.common.framework.model.InterfaceResponse;
import com.app.order.domain.cart.dto.AddCartItemRequest;
import com.app.order.domain.cart.dto.CartItemResponse;
import com.app.order.domain.cart.dto.UpdateCartItemRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 장바구니 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final CartService cartService;
    
    /**
     * 장바구니 아이템 추가
     */
    @PostMapping("/items")
    public ResponseEntity<InterfaceResponse<CartItemResponse>> addCartItem(
            @Valid @RequestBody AddCartItemRequest request) {
        
        log.info("장바구니 아이템 추가 API 호출 - 회원번호: {}", request.memberNo());
        
        CartItemResponse response = cartService.addCartItem(request);
        
        return ResponseEntity.ok(InterfaceResponse.<CartItemResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 장바구니 목록 조회
     */
    @GetMapping("/{memberNo}")
    public ResponseEntity<InterfaceResponse<List<CartItemResponse>>> getCartItems(
            @PathVariable String memberNo) {
        
        log.info("장바구니 목록 조회 API 호출 - 회원번호: {}", memberNo);
        
        List<CartItemResponse> response = cartService.getCartItems(memberNo);
        
        return ResponseEntity.ok(InterfaceResponse.<List<CartItemResponse>>builder()
            .success(response)
            .build());
    }
    
    /**
     * 장바구니 아이템 수정
     */
    @PutMapping("/items/{cartId}")
    public ResponseEntity<InterfaceResponse<CartItemResponse>> updateCartItem(
            @PathVariable Long cartId,
            @Valid @RequestBody UpdateCartItemRequest request) {
        
        log.info("장바구니 아이템 수정 API 호출 - ID: {}", cartId);
        
        CartItemResponse response = cartService.updateCartItem(cartId, request);
        
        return ResponseEntity.ok(InterfaceResponse.<CartItemResponse>builder()
            .success(response)
            .build());
    }
    
    /**
     * 장바구니 아이템 삭제
     */
    @DeleteMapping("/items/{cartId}")
    public ResponseEntity<InterfaceResponse<Void>> removeCartItem(
            @PathVariable Long cartId) {
        
        log.info("장바구니 아이템 삭제 API 호출 - ID: {}", cartId);
        
        cartService.removeCartItem(cartId);
        
        return ResponseEntity.ok(InterfaceResponse.<Void>builder()
            .success()
            .build());
    }
    
    /**
     * 장바구니 아이템 선택 토글
     */
    @PostMapping("/items/{cartId}/toggle")
    public ResponseEntity<InterfaceResponse<CartItemResponse>> toggleCartItemSelection(
            @PathVariable Long cartId) {
        
        log.info("장바구니 아이템 선택 토글 API 호출 - ID: {}", cartId);
        
        CartItemResponse response = cartService.toggleCartItemSelection(cartId);
        
        return ResponseEntity.ok(InterfaceResponse.<CartItemResponse>builder()
            .success(response)
            .build());
    }
}

package com.app.order.application;

import com.app.order.common.entity.TbCartPlEntity;
import com.app.order.domain.cart.dto.AddCartItemRequest;
import com.app.order.domain.cart.dto.CartItemResponse;
import com.app.order.domain.cart.dto.UpdateCartItemRequest;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import com.app.order.infrastructure.persistence.CartRepository;
import com.app.order.infrastructure.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 장바구니 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartService {
    
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    
    /**
     * 장바구니 아이템 추가
     */
    @Transactional
    public CartItemResponse addCartItem(AddCartItemRequest request) {
        log.info("장바구니 아이템 추가 - 회원번호: {}, 상품ID: {}", request.memberNo(), request.productId());
        
        // 상품 존재 여부 확인
        productRepository.findById(request.productId())
            .orElseThrow(() -> CommonResponseCode.PRODUCT_NOT_FOUND.exception());
        
        // 기존 장바구니 아이템 확인
        TbCartPlEntity existingItem = cartRepository.findByMemberNoAndProductId(
            request.memberNo(), request.productId()).orElse(null);
        
        TbCartPlEntity cartItem;
        if (existingItem != null) {
            // 기존 아이템 수량 증가
            cartItem = existingItem.updateQuantityWithCalculation(
                existingItem.getQuantity() + request.quantity());
        } else {
            // 새 아이템 생성
            cartItem = TbCartPlEntity.builder()
                .memberNo(request.memberNo())
                .productId(request.productId())
                .quantity(request.quantity())
                .unitPrice(request.unitPrice())
                .isSelectedYn("N")
                .build();
            cartItem.calculateTotalPrice();
        }
        
        TbCartPlEntity savedItem = cartRepository.save(cartItem);
        
        log.info("장바구니 아이템 추가 완료 - ID: {}", savedItem.getId());
        
        return CartItemResponse.builder()
            .cartId(savedItem.getId())
            .memberNo(savedItem.getMemberNo())
            .productId(savedItem.getProductId())
            .quantity(savedItem.getQuantity())
            .unitPrice(savedItem.getUnitPrice())
            .totalPrice(savedItem.getTotalPrice())
            .selected(savedItem.isSelected())
            .build();
    }
    
    /**
     * 장바구니 아이템 수정
     */
    @Transactional
    public CartItemResponse updateCartItem(Long cartId, UpdateCartItemRequest request) {
        log.info("장바구니 아이템 수정 - ID: {}, 수량: {}", cartId, request.quantity());
        
        TbCartPlEntity cartItem = cartRepository.findById(cartId)
            .orElseThrow(() -> CommonResponseCode.CART_ITEM_NOT_FOUND.exception());
        
        cartItem.updateQuantityWithCalculation(request.quantity());
        TbCartPlEntity savedItem = cartRepository.save(cartItem);
        
        log.info("장바구니 아이템 수정 완료 - ID: {}", savedItem.getId());
        
        return CartItemResponse.builder()
            .cartId(savedItem.getId())
            .memberNo(savedItem.getMemberNo())
            .productId(savedItem.getProductId())
            .quantity(savedItem.getQuantity())
            .unitPrice(savedItem.getUnitPrice())
            .totalPrice(savedItem.getTotalPrice())
            .selected(savedItem.isSelected())
            .build();
    }
    
    /**
     * 장바구니 아이템 삭제
     */
    @Transactional
    public void removeCartItem(Long cartId) {
        log.info("장바구니 아이템 삭제 - ID: {}", cartId);
        
        TbCartPlEntity cartItem = cartRepository.findById(cartId)
            .orElseThrow(() -> CommonResponseCode.CART_ITEM_NOT_FOUND.exception());
        
        cartRepository.delete(cartItem);
        
        log.info("장바구니 아이템 삭제 완료 - ID: {}", cartId);
    }
    
    /**
     * 장바구니 목록 조회
     */
    public List<CartItemResponse> getCartItems(String memberNo) {
        log.info("장바구니 목록 조회 - 회원번호: {}", memberNo);
        
        List<TbCartPlEntity> cartItems = cartRepository.findByMemberNo(memberNo);
        
        return cartItems.stream()
            .map(item -> CartItemResponse.builder()
                .cartId(item.getId())
                .memberNo(item.getMemberNo())
                .productId(item.getProductId())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .totalPrice(item.getTotalPrice())
                .selected(item.isSelected())
                .build())
            .toList();
    }
    
    /**
     * 장바구니 아이템 선택 토글
     */
    @Transactional
    public CartItemResponse toggleCartItemSelection(Long cartId) {
        log.info("장바구니 아이템 선택 토글 - ID: {}", cartId);
        
        TbCartPlEntity cartItem = cartRepository.findById(cartId)
            .orElseThrow(() -> CommonResponseCode.CART_ITEM_NOT_FOUND.exception());
        
        cartItem.toggleSelection();
        TbCartPlEntity savedItem = cartRepository.save(cartItem);
        
        log.info("장바구니 아이템 선택 토글 완료 - ID: {}, 선택여부: {}", 
            savedItem.getId(), savedItem.getIsSelectedYn());
        
        return CartItemResponse.builder()
            .cartId(savedItem.getId())
            .memberNo(savedItem.getMemberNo())
            .productId(savedItem.getProductId())
            .quantity(savedItem.getQuantity())
            .unitPrice(savedItem.getUnitPrice())
            .totalPrice(savedItem.getTotalPrice())
            .selected(savedItem.isSelected())
            .build();
    }
}

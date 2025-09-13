package com.app.order.application;

import com.app.order.common.entity.TbProductPlEntity;
import com.app.order.domain.order.dto.CreateOrderRequest;
import com.app.order.domain.order.dto.OrderResponse;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import com.app.order.infrastructure.persistence.OrderRepository;
import com.app.order.infrastructure.persistence.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class OrderServiceTest {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    private TbProductPlEntity testProduct;
    
    @BeforeEach
    void setUp() {
        // 테스트용 상품 생성
        testProduct = TbProductPlEntity.builder()
            .productCode("TEST001")
            .productName("테스트 상품")
            .price(new BigDecimal("10000"))
            .categoryId(1L)
            .stockQuantity(10)
            .soldoutYn("N")
            .build();
        
        productRepository.save(testProduct);
    }
    
    @Test
    @DisplayName("주문 생성 성공")
    void 주문생성_성공() {
        // Given
        CreateOrderRequest request = CreateOrderRequest.builder()
            .memberNo("MEMBER001")
            .items(List.of(
                new CreateOrderRequest.OrderItemRequest(testProduct.getId(), 2)
            ))
            .memo("테스트 주문")
            .build();
        
        // When
        OrderResponse response = orderService.createOrder(request);
        
        // Then
        assertThat(response).isNotNull();
        assertThat(response.orderNo()).isNotBlank();
        assertThat(response.memberNo()).isEqualTo("MEMBER001");
        assertThat(response.orderAmount()).isEqualByComparingTo(new BigDecimal("20000"));
    }
    
    @Test
    @DisplayName("재고 부족 시 주문 생성 실패")
    void 재고부족_주문생성_실패() {
        // Given
        CreateOrderRequest request = CreateOrderRequest.builder()
            .memberNo("MEMBER001")
            .items(List.of(
                new CreateOrderRequest.OrderItemRequest(testProduct.getId(), 100) // 재고 초과
            ))
            .build();
        
        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(request))
            .isInstanceOf(AppOrderCoreException.class)
            .hasMessageContaining(CommonResponseCode.INSUFFICIENT_STOCK.getMessage());
    }
    
    @Test
    @DisplayName("존재하지 않는 상품으로 주문 생성 실패")
    void 존재하지않는상품_주문생성_실패() {
        // Given
        CreateOrderRequest request = CreateOrderRequest.builder()
            .memberNo("MEMBER001")
            .items(List.of(
                new CreateOrderRequest.OrderItemRequest(999L, 1) // 존재하지 않는 상품
            ))
            .build();
        
        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(request))
            .isInstanceOf(AppOrderCoreException.class)
            .hasMessageContaining(CommonResponseCode.PRODUCT_NOT_FOUND.getMessage());
    }
}

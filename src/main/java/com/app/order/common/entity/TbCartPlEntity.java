package com.app.order.common.entity;

import com.app.order.common.framework.domain.BaseEntity;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_CART_PL")
public class TbCartPlEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CART_ID", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "MEMBER_NO", nullable = false, length = 32)
    private String memberNo;

    @NotNull
    @Column(name = "PRODUCT_ID", nullable = false)
    private Long productId;

    @NotNull
    @ColumnDefault("1")
    @Column(name = "QUANTITY", nullable = false)
    private Integer quantity;

    @NotNull
    @Column(name = "UNIT_PRICE", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "TOTAL_PRICE", precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @ColumnDefault("'N'")
    @Column(name = "IS_SELECTED_YN", length = 1)
    private String isSelectedYn;



    public TbCartPlEntity updateQuantity(Integer quantity) {
        this.quantity = quantity;
        this.totalPrice = this.unitPrice.multiply(BigDecimal.valueOf(quantity));
        return this;
    }

    public TbCartPlEntity updateIsSelectedYn(String isSelectedYn) {
        this.isSelectedYn = isSelectedYn;
        return this;
    }

    /**
     * 총 가격 계산
     */
    public void calculateTotalPrice() {
        this.totalPrice = this.unitPrice.multiply(BigDecimal.valueOf(this.quantity));
    }

    /**
     * 수량 업데이트 (총 가격 자동 계산)
     * @param quantity 새로운 수량
     * @return 업데이트된 엔티티
     */
    public TbCartPlEntity updateQuantityWithCalculation(Integer quantity) {
        if (quantity <= 0) {
            throw CommonResponseCode.CART_ITEM_ZERO.exception();
        }
        this.quantity = quantity;
        calculateTotalPrice();
        return this;
    }

    /**
     * 선택 상태 토글
     * @return 업데이트된 엔티티
     */
    public TbCartPlEntity toggleSelection() {
        this.isSelectedYn = "Y".equals(this.isSelectedYn) ? "N" : "Y";
        return this;
    }

    /**
     * 선택 여부 확인
     * @return 선택 여부
     */
    public boolean isSelected() {
        return "Y".equals(this.isSelectedYn);
    }

}

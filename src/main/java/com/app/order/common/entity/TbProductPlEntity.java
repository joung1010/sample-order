package com.app.order.common.entity;

import com.app.order.common.framework.domain.BaseEntity;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_PRODUCT_PL")
public class TbProductPlEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRODUCT_ID", nullable = false)
    private Long id;

    @Size(max = 50)
    @NotNull
    @Column(name = "PRODUCT_CODE", nullable = false, length = 50)
    private String productCode;

    @Size(max = 255)
    @NotNull
    @Column(name = "PRODUCT_NAME", nullable = false)
    private String productName;

    @Lob
    @Column(name = "DESCRIPTION")
    private String description;

    @NotNull
    @Column(name = "PRICE", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull
    @Column(name = "CATEGORY_ID", nullable = false)
    private Long categoryId;

    @ColumnDefault("0")
    @Column(name = "STOCK_QUANTITY")
    private Integer stockQuantity;

    @Size(max = 1)
    @ColumnDefault("'N'")
    @Column(name = "SOLDOUT_YN", length = 1)
    private String soldoutYn;

    /**
     * 재고 수량 업데이트
     * @param newStockQuantity 새로운 재고 수량
     * @return 업데이트된 엔티티
     */
    public TbProductPlEntity updateStockQuantity(Integer newStockQuantity) {
        this.stockQuantity = newStockQuantity;
        return this;
    }

    /**
     * 품절 여부 업데이트
     * @param soldoutYn 품절 여부 (Y/N)
     * @return 업데이트된 엔티티
     */
    public TbProductPlEntity updateSoldoutYn(String soldoutYn) {
        this.soldoutYn = soldoutYn;
        return this;
    }

    /**
     * 재고 차감
     * @param quantity 차감할 수량
     * @return 업데이트된 엔티티
     */
    public TbProductPlEntity decreaseStock(Integer quantity) {
        if (this.stockQuantity < quantity) {
            throw CommonResponseCode.INSUFFICIENT_STOCK.exception();
        }
        this.stockQuantity -= quantity;
        
        // 재고가 0이 되면 품절 처리
        if (this.stockQuantity == 0) {
            this.soldoutYn = "Y";
        }
        
        return this;
    }

    /**
     * 재고 증가
     * @param quantity 증가할 수량
     * @return 업데이트된 엔티티
     */
    public TbProductPlEntity increaseStock(Integer quantity) {
        this.stockQuantity += quantity;
        
        // 재고가 있으면 품절 해제
        if (this.stockQuantity > 0 && "Y".equals(this.soldoutYn)) {
            this.soldoutYn = "N";
        }
        
        return this;
    }

    /**
     * 재고 충분 여부 확인
     * @param quantity 확인할 수량
     * @return 재고 충분 여부
     */
    public boolean hasEnoughStock(Integer quantity) {
        return this.stockQuantity >= quantity;
    }

    /**
     * 품절 여부 확인
     * @return 품절 여부
     */
    public boolean isSoldOut() {
        return "Y".equals(this.soldoutYn) || this.stockQuantity <= 0;
    }

}

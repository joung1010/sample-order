package com.app.order.common.entity;

import com.app.order.common.framework.domain.BaseEntity;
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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_ORDER_DETAIL_PD")
public class TbOrderDetailPd extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_DETAIL_ID", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "ORDER_ID", nullable = false)
    private Long orderId;

    @NotNull
    @Column(name = "PRODUCT_ID", nullable = false)
    private Long productId;

    @Size(max = 50)
    @NotNull
    @Column(name = "PRODUCT_CODE", nullable = false, length = 50)
    private String productCode;

    @Size(max = 255)
    @NotNull
    @Column(name = "PRODUCT_NAME", nullable = false)
    private String productName;

    @Column(name = "CATEGORY_ID")
    private Long categoryId;

    @NotNull
    @Column(name = "QUANTITY", nullable = false)
    private Integer quantity;

    @NotNull
    @Column(name = "UNIT_PRICE", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "TOTAL_PRICE", precision = 15, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "PRODUCT_OPTIONS")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> productOptions;

    @Size(max = 1)
    @ColumnDefault("'N'")
    @Column(name = "DEL_YN", length = 1)
    private String delYn;


}

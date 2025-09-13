package com.app.order.common.entity;

import com.app.order.common.framework.domain.BaseEntity;
import com.app.order.common.enums.OrderStatusCode;
import com.app.order.exception.AppOrderCoreException;
import com.app.order.exception.CommonResponseCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_ORDER_PL")
public class TbOrderPl extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID", nullable = false)
    private Long id;

    @Size(max = 30)
    @NotNull
    @Column(name = "ORDER_NO", nullable = false, length = 30)
    private String orderNo;

    @Size(max = 32)
    @NotNull
    @Column(name = "MEMBER_NO", nullable = false, length = 32)
    private String memberNo;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "ORDER_DTTM")
    private LocalDateTime orderDttm;

    @Size(max = 8)
    @Column(name = "ORDER_DATE", length = 8)
    private String orderDate;

    @Size(max = 6)
    @Column(name = "ORDER_TIME", length = 4)
    private String orderTime;

    @Size(max = 20)
    @ColumnDefault("'W'")
    @Column(name = "ORDER_STATUS", length = 20)
    private String orderStatus;

    @NotNull
    @Column(name = "ORDER_AMOUNT", nullable = false, precision = 15, scale = 2)
    private BigDecimal orderAmount;

    @Column(name = "PAYMENT_AMOUNT", precision = 15, scale = 2)
    private BigDecimal paymentAmount;

    @Lob
    @Column(name = "ORDER_MEMO")
    private String orderMemo;

    @Lob
    @Column(name = "ADMIN_MEMO")
    private String adminMemo;

    @Size(max = 500)
    @Column(name = "CANCEL_REASON", length = 500)
    private String cancelReason;

    @Column(name = "CANCEL_DTTM")
    private LocalDateTime cancelDttm;

    @Size(max = 1)
    @ColumnDefault("'N'")
    @Column(name = "DEL_YN", length = 1)
    private String delYn;

    @Size(max = 32)
    @Column(name = "APPR_NO", length = 32)
    private String apprNo;

    @Size(max = 32)
    @Column(name = "ORDER_UNI_NO", length = 32)
    private String orderUniNo;

    public TbOrderPl updateOrderStatus(final String orderStatus) {
        this.orderStatus = orderStatus;
        return this;
    }

    /**
     * 주문 취소 가능 여부 확인
     */
    public boolean isCancellable() {
        return OrderStatusCode.WAIT.getCode().equals(this.orderStatus) || 
               OrderStatusCode.CREATE.getCode().equals(this.orderStatus);
    }

    /**
     * 주문 취소
     */
    public void cancel(String reason) {
        if (!isCancellable()) {
            throw CommonResponseCode.INVALID_ORDER_STATUS.exception();
        }
        this.orderStatus = OrderStatusCode.CANCEL.getCode();
        this.cancelReason = reason;
        this.cancelDttm = LocalDateTime.now();
    }

    /**
     * 결제 완료 처리
     */
    public void completePayment(BigDecimal amount) {
        this.orderStatus = OrderStatusCode.DONE.getCode();
        this.paymentAmount = amount;
    }

    /**
     * 결제 실패 처리
     */
    public void failPayment() {
        this.orderStatus = OrderStatusCode.FAIL.getCode();
    }

    /**
     * 주문 상태가 특정 상태인지 확인
     */
    public boolean hasStatus(OrderStatusCode status) {
        return status.getCode().equals(this.orderStatus);
    }

}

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

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_PAYMENT_PM")
public class TbPaymentPm extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAYMENT_ID", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "ORDER_ID", nullable = false)
    private Long orderId;

    @Size(max = 30)
    @NotNull
    @Column(name = "PAYMENT_NO", nullable = false, length = 30)
    private String paymentNo;

    @NotNull
    @Column(name = "PAYMENT_AMOUNT", nullable = false, precision = 15, scale = 2)
    private BigDecimal paymentAmount;

    @Size(max = 20)
    @Column(name = "PAYMENT_STATUS", length = 20)
    private String paymentStatus;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "PAYMENT_DTTM")
    private LocalDateTime paymentDttm;

    @Size(max = 8)
    @Column(name = "PAYMENT_DATE", length = 8)
    private String paymentDate;

    @Size(max = 6)
    @Column(name = "PAYMENT_TIME", length = 4)
    private String paymentTime;

    @Size(max = 50)
    @Column(name = "PG_COMPANY", length = 50)
    private String pgCompany;

    @Size(max = 100)
    @Column(name = "PG_TID", length = 100)
    private String pgTid;

    @Size(max = 10)
    @Column(name = "PG_RESPONSE_CODE", length = 10)
    private String pgResponseCode;

    @Size(max = 200)
    @Column(name = "PG_RESPONSE_MSG", length = 200)
    private String pgResponseMsg;

    @Size(max = 1)
    @ColumnDefault("'N'")
    @Column(name = "DEL_YN", length = 1)
    private String delYn;


}

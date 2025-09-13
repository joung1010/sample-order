package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbPaymentPm is a Querydsl query type for TbPaymentPm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbPaymentPm extends EntityPathBase<TbPaymentPm> {

    private static final long serialVersionUID = -1894838605L;

    public static final QTbPaymentPm tbPaymentPm = new QTbPaymentPm("tbPaymentPm");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final StringPath delYn = createString("delYn");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final NumberPath<Long> orderId = createNumber("orderId", Long.class);

    public final NumberPath<java.math.BigDecimal> paymentAmount = createNumber("paymentAmount", java.math.BigDecimal.class);

    public final StringPath paymentDate = createString("paymentDate");

    public final DateTimePath<java.time.LocalDateTime> paymentDttm = createDateTime("paymentDttm", java.time.LocalDateTime.class);

    public final StringPath paymentNo = createString("paymentNo");

    public final StringPath paymentStatus = createString("paymentStatus");

    public final StringPath paymentTime = createString("paymentTime");

    public final StringPath pgCompany = createString("pgCompany");

    public final StringPath pgResponseCode = createString("pgResponseCode");

    public final StringPath pgResponseMsg = createString("pgResponseMsg");

    public final StringPath pgTid = createString("pgTid");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public QTbPaymentPm(String variable) {
        super(TbPaymentPm.class, forVariable(variable));
    }

    public QTbPaymentPm(Path<? extends TbPaymentPm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbPaymentPm(PathMetadata metadata) {
        super(TbPaymentPm.class, metadata);
    }

}


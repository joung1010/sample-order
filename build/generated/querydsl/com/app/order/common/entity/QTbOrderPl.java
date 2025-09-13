package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbOrderPl is a Querydsl query type for TbOrderPl
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbOrderPl extends EntityPathBase<TbOrderPl> {

    private static final long serialVersionUID = -301730310L;

    public static final QTbOrderPl tbOrderPl = new QTbOrderPl("tbOrderPl");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final StringPath adminMemo = createString("adminMemo");

    public final StringPath apprNo = createString("apprNo");

    public final DateTimePath<java.time.LocalDateTime> cancelDttm = createDateTime("cancelDttm", java.time.LocalDateTime.class);

    public final StringPath cancelReason = createString("cancelReason");

    public final StringPath delYn = createString("delYn");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final StringPath memberNo = createString("memberNo");

    public final NumberPath<java.math.BigDecimal> orderAmount = createNumber("orderAmount", java.math.BigDecimal.class);

    public final StringPath orderDate = createString("orderDate");

    public final DateTimePath<java.time.LocalDateTime> orderDttm = createDateTime("orderDttm", java.time.LocalDateTime.class);

    public final StringPath orderMemo = createString("orderMemo");

    public final StringPath orderNo = createString("orderNo");

    public final StringPath orderStatus = createString("orderStatus");

    public final StringPath orderTime = createString("orderTime");

    public final StringPath orderUniNo = createString("orderUniNo");

    public final NumberPath<java.math.BigDecimal> paymentAmount = createNumber("paymentAmount", java.math.BigDecimal.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public QTbOrderPl(String variable) {
        super(TbOrderPl.class, forVariable(variable));
    }

    public QTbOrderPl(Path<? extends TbOrderPl> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbOrderPl(PathMetadata metadata) {
        super(TbOrderPl.class, metadata);
    }

}


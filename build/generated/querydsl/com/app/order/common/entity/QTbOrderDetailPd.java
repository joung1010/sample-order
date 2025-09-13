package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbOrderDetailPd is a Querydsl query type for TbOrderDetailPd
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbOrderDetailPd extends EntityPathBase<TbOrderDetailPd> {

    private static final long serialVersionUID = -1712405597L;

    public static final QTbOrderDetailPd tbOrderDetailPd = new QTbOrderDetailPd("tbOrderDetailPd");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final NumberPath<Long> categoryId = createNumber("categoryId", Long.class);

    public final StringPath delYn = createString("delYn");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final NumberPath<Long> orderId = createNumber("orderId", Long.class);

    public final StringPath productCode = createString("productCode");

    public final NumberPath<Long> productId = createNumber("productId", Long.class);

    public final StringPath productName = createString("productName");

    public final MapPath<String, Object, SimplePath<Object>> productOptions = this.<String, Object, SimplePath<Object>>createMap("productOptions", String.class, Object.class, SimplePath.class);

    public final NumberPath<Integer> quantity = createNumber("quantity", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public final NumberPath<java.math.BigDecimal> totalPrice = createNumber("totalPrice", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> unitPrice = createNumber("unitPrice", java.math.BigDecimal.class);

    public QTbOrderDetailPd(String variable) {
        super(TbOrderDetailPd.class, forVariable(variable));
    }

    public QTbOrderDetailPd(Path<? extends TbOrderDetailPd> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbOrderDetailPd(PathMetadata metadata) {
        super(TbOrderDetailPd.class, metadata);
    }

}


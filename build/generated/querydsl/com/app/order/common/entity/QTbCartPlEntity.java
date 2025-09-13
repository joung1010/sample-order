package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbCartPlEntity is a Querydsl query type for TbCartPlEntity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbCartPlEntity extends EntityPathBase<TbCartPlEntity> {

    private static final long serialVersionUID = -1488340433L;

    public static final QTbCartPlEntity tbCartPlEntity = new QTbCartPlEntity("tbCartPlEntity");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath isSelectedYn = createString("isSelectedYn");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final StringPath memberNo = createString("memberNo");

    public final NumberPath<Long> productId = createNumber("productId", Long.class);

    public final NumberPath<Integer> quantity = createNumber("quantity", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public final NumberPath<java.math.BigDecimal> totalPrice = createNumber("totalPrice", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> unitPrice = createNumber("unitPrice", java.math.BigDecimal.class);

    public QTbCartPlEntity(String variable) {
        super(TbCartPlEntity.class, forVariable(variable));
    }

    public QTbCartPlEntity(Path<? extends TbCartPlEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbCartPlEntity(PathMetadata metadata) {
        super(TbCartPlEntity.class, metadata);
    }

}


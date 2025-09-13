package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbProductPlEntity is a Querydsl query type for TbProductPlEntity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbProductPlEntity extends EntityPathBase<TbProductPlEntity> {

    private static final long serialVersionUID = -609930466L;

    public static final QTbProductPlEntity tbProductPlEntity = new QTbProductPlEntity("tbProductPlEntity");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final NumberPath<Long> categoryId = createNumber("categoryId", Long.class);

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final NumberPath<java.math.BigDecimal> price = createNumber("price", java.math.BigDecimal.class);

    public final StringPath productCode = createString("productCode");

    public final StringPath productName = createString("productName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public final StringPath soldoutYn = createString("soldoutYn");

    public final NumberPath<Integer> stockQuantity = createNumber("stockQuantity", Integer.class);

    public QTbProductPlEntity(String variable) {
        super(TbProductPlEntity.class, forVariable(variable));
    }

    public QTbProductPlEntity(Path<? extends TbProductPlEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbProductPlEntity(PathMetadata metadata) {
        super(TbProductPlEntity.class, metadata);
    }

}


package com.app.order.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QTbCategoryPmEntity is a Querydsl query type for TbCategoryPmEntity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTbCategoryPmEntity extends EntityPathBase<TbCategoryPmEntity> {

    private static final long serialVersionUID = -1957363378L;

    public static final QTbCategoryPmEntity tbCategoryPmEntity = new QTbCategoryPmEntity("tbCategoryPmEntity");

    public final com.app.order.common.framework.domain.QBaseEntity _super = new com.app.order.common.framework.domain.QBaseEntity(this);

    public final StringPath categoryAliasName = createString("categoryAliasName");

    public final StringPath categoryCode = createString("categoryCode");

    public final NumberPath<Integer> categoryDepth = createNumber("categoryDepth", Integer.class);

    public final StringPath categoryName = createString("categoryName");

    public final StringPath categoryPath = createString("categoryPath");

    public final StringPath delYn = createString("delYn");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> lastModifyDateTime = _super.lastModifyDateTime;

    //inherited
    public final StringPath lastModifyUserId = _super.lastModifyUserId;

    public final NumberPath<Long> parentCategoryId = createNumber("parentCategoryId", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> registerDateTime = _super.registerDateTime;

    //inherited
    public final StringPath registerUserId = _super.registerUserId;

    public final NumberPath<Integer> sortOrder = createNumber("sortOrder", Integer.class);

    public QTbCategoryPmEntity(String variable) {
        super(TbCategoryPmEntity.class, forVariable(variable));
    }

    public QTbCategoryPmEntity(Path<? extends TbCategoryPmEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTbCategoryPmEntity(PathMetadata metadata) {
        super(TbCategoryPmEntity.class, metadata);
    }

}


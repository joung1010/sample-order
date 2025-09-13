package com.app.order.common.entity;

import com.app.order.common.framework.domain.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.time.Instant;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@DynamicUpdate
@Table(name = "TB_CATEGORY_PM")
public class TbCategoryPmEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CATEGORY_ID", nullable = false)
    private Long id;

    @Size(max = 10)
    @NotNull
    @Column(name = "CATEGORY_CODE", nullable = false, length = 10)
    private String categoryCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "CATEGORY_NAME", nullable = false, length = 100)
    private String categoryName;

    @Size(max = 100)
    @NotNull
    @Column(name = "CATEGORY_ALIAS_NAME", nullable = false, length = 100)
    private String categoryAliasName;

    @Column(name = "PARENT_CATEGORY_ID")
    private Long parentCategoryId;

    @ColumnDefault("1")
    @Column(name = "CATEGORY_DEPTH")

    private Integer categoryDepth;
    @Min(1) @Max(3)
    @ColumnDefault("0")
    @Column(name = "SORT_ORDER")
    private Integer sortOrder;

    @Size(max = 1)
    @ColumnDefault("'Y'")
    @Column(name = "DEL_YN", length = 1)
    private String delYn;

    @Size(max = 500)
    @Column(name = "CATEGORY_PATH", length = 500)
    private String categoryPath;

}

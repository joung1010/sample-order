package com.app.order.common.framework.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Getter
@Setter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@MappedSuperclass
public class BaseEntity {

    @Column(name = "REG_USER_ID", length = 32, updatable = false)
    @CreatedBy
    private String registerUserId;

    @Column(name = "LAST_MOD_ID", length = 32)
    @LastModifiedBy
    private String lastModifyUserId;

    @Column(name = "REG_DTTM", updatable = false)
    @CreatedDate
    private LocalDateTime registerDateTime;

    @Column(name = "LAST_MOD_DTTM")
    @LastModifiedDate
    private LocalDateTime lastModifyDateTime;

    @PrePersist
    public void onPrePersist() {

        this.registerUserId = StringUtils.isNotBlank(this.registerUserId)
                ? this.registerUserId
                : "SYSTEM";
        this.lastModifyUserId = StringUtils.isNotBlank(this.lastModifyUserId)
                ? this.lastModifyUserId
                : "SYSTEM";

        this.registerDateTime = ObjectUtils.isNotEmpty(this.registerDateTime)
                ? this.registerDateTime
                : LocalDateTime.now();
        this.lastModifyDateTime = ObjectUtils.isNotEmpty(this.lastModifyDateTime)
                ? this.lastModifyDateTime
                : LocalDateTime.now();
    }

    @PreUpdate
    public void onPreUpdate() {
        this.lastModifyUserId = StringUtils.isNotBlank(this.lastModifyUserId)
                ? this.lastModifyUserId
                : "SYSTEM";

        this.lastModifyDateTime = LocalDateTime.now();
    }

}

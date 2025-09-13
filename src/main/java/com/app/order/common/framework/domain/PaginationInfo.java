package com.app.order.common.framework.domain;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PaginationInfo {
    private int pageNo;
    private int limit;
    private int offset;

    public static PaginationInfo fromRestHeader(com.app.order.common.framework.standard.Pagination pagination) {
        return PaginationInfo.builder()
                .pageNo(pagination.getPageNo())
                .limit(pagination.getLimit())
                .offset((pagination.getPageNo() - 1) * pagination.getLimit())
                .build();
    }
}

package com.app.order.common.framework.domain;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class PaginationList<T> extends ArrayList<T> {
    private final PaginationInfo paginationInfo;
    private final int totalCount;
    private final int totalPages;

    public PaginationList(PaginationInfo paginationInfo, int totalCount) {
        this.paginationInfo = paginationInfo;
        this.totalCount = totalCount;
        this.totalPages = (int) Math.ceil((double) totalCount / paginationInfo.getLimit());
    }
}

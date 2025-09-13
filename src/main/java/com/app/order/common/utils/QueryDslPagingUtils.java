package com.app.order.common.utils;

import com.app.order.common.framework.domain.PaginationInfo;
import com.app.order.common.framework.domain.PaginationList;
import com.app.order.common.framework.standard.Pagination;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.LongSupplier;

@UtilityClass
public class QueryDslPagingUtils {

    /**
     *
     * @param pagination 페이징
     * @param function   조회 함수
     * @param supplier   총 건수 계산 함수
     * @return 페이징 리스트
     */
    public <T, U extends Pagination> PaginationList<T> convertPaginationList(
            U pagination
            , Function<PaginationInfo, List<T>> function
            , LongSupplier supplier) {

        PaginationInfo paginationInfo = PaginationInfo.fromRestHeader(pagination);

        List<T> list = function.apply(paginationInfo);

        int count;
        if (paginationInfo.getPageNo() != 1) {
            Integer totalCount = pagination.getTotalCount();
            count = Objects.nonNull(totalCount) ? totalCount : (int) supplier.getAsLong();
        } else {
            if (list.size() < paginationInfo.getLimit()) {
                count = list.size();
            } else {
                count = (int) supplier.getAsLong();
            }
        }

        PaginationList<T> paginationList = new PaginationList<>(paginationInfo, count);
        paginationList.addAll(list);

        return paginationList;
    }

}

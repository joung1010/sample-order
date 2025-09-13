package com.app.order.common.enums;

import com.app.order.common.framework.standard.CommonCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Getter
public enum OrderStatusCode implements CommonCode {

    CREATE("N","주문생성")
    , WAIT("W","결제대기")
    , DONE("A","결제완료")
    , FAIL("F","결제실패")
    , CANCEL("C","결제취소")

    ;
    private final String code;
    private final String description;
    
    /**
     * 코드로 OrderStatusCode 찾기
     */
    public static OrderStatusCode fromCode(String code) {
        for (OrderStatusCode status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown order status code: " + code);
    }
}

package com.app.order.common.enums;

import com.app.order.common.framework.standard.CommonCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PaymentResultCode implements CommonCode {

    SUCCESS("SUCCESS","성공")
    , FAIL("FAILED","실패")
    , PENDING("PENDING","처리중")
    , CANCEL("CANCEL","취소")
    , REFUND("REFUND","환불")
    ;

    private final String code;
    private final String description;
    
    /**
     * 코드로 PaymentResultCode 찾기
     */
    public static PaymentResultCode fromCode(String code) {
        for (PaymentResultCode status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown payment result code: " + code);
    }
}

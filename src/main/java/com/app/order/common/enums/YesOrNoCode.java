package com.app.order.common.enums;

import com.app.order.common.framework.standard.CommonCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum YesOrNoCode implements CommonCode {

    YES("Y","예")
    , NO("N","아니오")
    ;

    private final String code;
    private final String description;
}

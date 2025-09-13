package com.app.order.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.text.MessageFormat;

@Getter
@RequiredArgsConstructor
public enum CommonResponseCode {

    SUCCESS("0000", "success")
    , VALIDATION_ERROR("0010", "유효성 검사 실패: {0}")
    , PRODUCT_NOT_FOUND("1000", "상품이 존재하지 않습니다.")
    , PRODUCT_SOLD_OUT("1010", "상품이 매진 되었습니다..")
    , CART_ITEM_NOT_FOUND("1020", "수정할 상품이 존재하지 않습니다.")
    , CART_ITEM_ZERO("1030", "상품은 1개 이상 존재 해야합니다.")
    , SOLD_OUT("1040", "해당 상품은 이미 품절되었습니다.")
    , INSUFFICIENT_STOCK("1050", "상품 재고가 부족합니다.")
    , DUPLICATE_ORDER("1060", "중복된 주문번호입니다.")
    , ORDER_NOT_FOUND("1070", "주문을 찾을 수 없습니다.")
    , INVALID_ORDER_STATUS("1080", "잘못된 주문 상태입니다.")
    , PAYMENT_NOT_FOUND("1090", "결제를 찾을 수 없습니다.")
    , PAYMENT_AMOUNT_MISMATCH("1100", "결제 금액이 일치하지 않습니다.")
    , PAYMENT_ALREADY_PROCESSED("1110", "이미 처리된 결제입니다.")
    , MEMBER_NOT_FOUND("2000", "회원을 찾을 수 없습니다.")
    , NETWORK_ERROR("4000", "네트워크 통신 오류")
    , SERVER_ERROR("9999", "서버 오류가 발생했습니다.");

    private final String code;
    private final String message;

    public AppOrderCoreException exception(Object... args) {
        String formattedMessage = formatMessage(args);
        return new AppOrderCoreException(this, formattedMessage);
    }

    private String formatMessage(Object... args) {

        if (args.length == 0) {
            return this.message;
        }

        return MessageFormat.format(this.message, args);
    }

}

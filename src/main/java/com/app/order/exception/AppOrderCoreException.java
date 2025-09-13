package com.app.order.exception;

import lombok.Getter;

@Getter
public class AppOrderCoreException extends RuntimeException {

    private String resultCode;
    private String resultMessage;

    public AppOrderCoreException(String resultCode, String resultMessage) {
        super(resultMessage);
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
    }

    public AppOrderCoreException(Throwable cause, String resultCode, String resultMessage) {
        super(cause);
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
    }

    public AppOrderCoreException(Throwable cause) {
        super(cause);
        this.resultCode = CommonResponseCode.SERVER_ERROR.getCode();
        this.resultMessage = cause.getMessage();
    }


    public AppOrderCoreException(CommonResponseCode code, String formattedMessage) {
        super(formattedMessage);
        this.resultCode = code.getCode();
        this.resultMessage = formattedMessage;
    }


}

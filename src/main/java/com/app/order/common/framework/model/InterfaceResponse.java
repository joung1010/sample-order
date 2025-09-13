package com.app.order.common.framework.model;

import com.app.order.exception.CommonResponseCode;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterfaceResponse<T> {

    public String responseCode;
    public String responseMessage;
    T data;

    public static class InterfaceResponseBuilder<T> {

        public InterfaceResponseBuilder<T> success(T data) {
            this.responseCode = CommonResponseCode.SUCCESS.getCode();
            this.responseMessage = CommonResponseCode.SUCCESS.getMessage();
            this.data = data;
            return this;
        }

        public InterfaceResponseBuilder<T> success() {
            this.responseCode = CommonResponseCode.SUCCESS.getCode();
            this.responseMessage = CommonResponseCode.SUCCESS.getMessage();
            return this;
        }

        public InterfaceResponseBuilder<T> failure(final String code, final String message) {
            this.responseCode = code;
            this.responseMessage = message;
            return this;
        }

        public InterfaceResponseBuilder<T> failure(CommonResponseCode code) {
            this.responseCode = code.getCode();
            this.responseMessage = code.getMessage();
            return this;
        }

    }
}

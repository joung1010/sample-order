package com.app.order.exception;


import com.app.order.common.framework.model.InterfaceResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.MessageFormat;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor

@ControllerAdvice
public class ExceptionControllerAdvice {

    @ResponseBody
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Object handleMethodArgumentsNotValidException(
            final HttpServletRequest request,
            final MethodArgumentNotValidException e
    ) {

        final String requestUri = request.getRequestURI();
        log.error("요청 URL: {}, 시스템 오류: {}", requestUri, e.getMessage());


        String errorMessages = e.getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        String message = CommonResponseCode.VALIDATION_ERROR.getMessage();
        String format = MessageFormat.format(message, errorMessages);

        return InterfaceResponse.<Object>builder()
                .failure(CommonResponseCode.VALIDATION_ERROR.getCode(), format)
                .build();
    }


    @ResponseBody
    @ExceptionHandler(value = BindException.class)
    public Object handleBindException(
            final HttpServletRequest request,
            final BindException e
    ) {

        final String requestUri = request.getRequestURI();
        log.error("요청 URL: {}, 시스템 오류(바인드): {}", requestUri, e.getMessage());


        String errorMessages = e.getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        String message = CommonResponseCode.VALIDATION_ERROR.getMessage();
        String format = MessageFormat.format(message, errorMessages);

        return InterfaceResponse.<Object>builder()
                .failure(CommonResponseCode.VALIDATION_ERROR.getCode(), format)
                .build();
    }


    @ResponseBody
    @ExceptionHandler(value = {Exception.class, RuntimeException.class, AppOrderCoreException.class})
    public Object handleException(
            final HttpServletRequest request,
            final Exception e
    ) {

        final String requestUri = request.getRequestURI();
        log.error("요청 URL: {}, 시스템 오류: {}", requestUri, e.getMessage());


        String resultCode;
        String resultMessage;
        if (e instanceof AppOrderCoreException) {
            resultCode = ((AppOrderCoreException) e).getResultCode();
            resultMessage = ((AppOrderCoreException) e).getResultMessage();
        } else {
            resultCode = CommonResponseCode.SERVER_ERROR.getCode();
            resultMessage = CommonResponseCode.SERVER_ERROR.getMessage();
        }


        return InterfaceResponse.<Object>builder()
                .failure(resultCode, resultMessage)
                .build();
    }


}

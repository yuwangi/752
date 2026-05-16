package com.longmao.speech.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        e.printStackTrace();
        String msg = e.getMessage();
        if (msg == null) {
            msg = "Unknown Error: " + e.getClass().getSimpleName();
        }
        return Result.error(msg);
    }
}

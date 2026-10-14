package com.ecommerce.order.exception;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class FeignGlobalExceptionHandler {
    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<String> handleFeignNotFound(FeignException.NotFound ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.contentUTF8()); //ex.contentUTF8() :- It extracts the response body returned by Inventory Service.
    }


 /*   @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> handleFeignException(FeignException ex) {

        HttpStatus status = HttpStatus.BAD_GATEWAY;

        if (ex.status() == 404) {
            status = HttpStatus.NOT_FOUND;
        } else if (ex.status() == 400) {
            status = HttpStatus.BAD_REQUEST;
        } else if (ex.status() == 503) {
            status = HttpStatus.SERVICE_UNAVAILABLE;
        }

        return ResponseEntity
                .status(status)
                .body("Error communicating with a downstream service");
    }*/
}

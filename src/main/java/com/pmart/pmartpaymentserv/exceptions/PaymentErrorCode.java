package com.pmart.pmartpaymentserv.exceptions;

import org.springframework.http.HttpStatus;

public enum PaymentErrorCode {
    STRIPE_ERROR(HttpStatus.BAD_GATEWAY),
    PAYPAL_ERROR(HttpStatus.BAD_GATEWAY),
    GATEWAY_NOT_FOUND(HttpStatus.NOT_FOUND),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST),
    PAYMENT_TIMEOUT(HttpStatus.REQUEST_TIMEOUT),
    UNKNOWN_ERROR(HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST);

    private final HttpStatus httpStatus;

    PaymentErrorCode(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
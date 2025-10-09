package com.pmart.pmartpaymentserv.advises;

import com.pmart.pmartpaymentserv.exceptions.ApiErrorResponse;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

/**
 * Centralized exception handler for all controllers.
 * Handles both PaymentProcessingException and generic runtime exceptions.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles all payment-related exceptions with proper HTTP status mapping.
     */
    @ExceptionHandler(PaymentProcessingException.class)
    public ResponseEntity<ApiErrorResponse> handlePaymentException(PaymentProcessingException ex) {
        PaymentErrorCode errorCode = ex.getErrorCode();
        String traceId = MDC.get("traceId");

        logger.error("[TraceID: {}] Payment error [{}] for gateway '{}': {}",
                traceId, errorCode.name(), ex.getGateway(), ex.getMessage(), ex);

        ApiErrorResponse response = ApiErrorResponse.builder()
                .timestamp(Instant.now().toString())
                .errorCode(errorCode.name())
                .status(errorCode.getHttpStatus().value())
                .gateway(ex.getGateway())
                .message(ex.getMessage())
                .traceId(traceId)
                .build();

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    /**
     * Handles any unexpected errors globally.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {
        String traceId = MDC.get("traceId");

        logger.error("[TraceID: {}] Unexpected error: {}", traceId, ex.getMessage(), ex);

        ApiErrorResponse response = ApiErrorResponse.builder()
                .timestamp(Instant.now().toString())
                .errorCode(PaymentErrorCode.UNKNOWN_ERROR.name())
                .status(PaymentErrorCode.UNKNOWN_ERROR.getHttpStatus().value())
                .message("Unexpected error occurred. Please contact support.")
                .traceId(traceId)
                .build();

        return ResponseEntity
                .status(PaymentErrorCode.UNKNOWN_ERROR.getHttpStatus())
                .body(response);
    }
}
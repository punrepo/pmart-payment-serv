package com.pmart.pmartpaymentserv.exceptions;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
/*
    Using @Builder from Lombok keeps the response immutable and easy to construct.
 */
public class ApiErrorResponse {
    private final String timestamp;
    private final String errorCode;
    private final int status;
    private final String message;
    private final String gateway;
    private final String traceId;
}

/* Some example Responses:
=> Stripe Exception
    {
      "timestamp": "2025-10-08T22:42:16Z",
      "errorCode": "STRIPE_ERROR",
      "status": 502,
      "gateway": "stripe",
      "message": "Stripe API error: Invalid API key",
        "traceId": "6a19e3c9-92cb-4c31-93b8-9dc713fb09c4"

    }
=> Unsupported Gateway
    {
      "timestamp": "2025-10-08T22:43:05Z",
      "errorCode": "GATEWAY_NOT_FOUND",
      "status": 404,
      "gateway": "crypto",
      "message": "Payment gateway not supported: crypto",
      "traceId": "8b19e3c9-92cb-4c31-93b8-9dc713fb08d1"
    }
=> Unexpected Server Error
    {
      "timestamp": "2025-10-08T22:44:30Z",
      "errorCode": "UNKNOWN_ERROR",
      "status": 500,
      "message": "Unexpected error occurred. Please contact support.",
       "traceId": "9c19e3c9-92cb-4c31-93b8-9dc713fb06b9"
    }
*/
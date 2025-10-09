package com.pmart.pmartpaymentserv.services;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.enums.PaymentType;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGateway;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGatewayFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    private PaymentGateway paymentGateway;
    private final PaymentGatewayFactory factory;

    public PaymentServiceImpl(PaymentGatewayFactory factory) {
        this.factory = factory;
    }

    public String  generatePaymentLink(String gateway,
                                        PaymentRequestDTO paymentRequest){

        //Marked it optional at DTO level, but validate conditionally in this service layer depending
        // on payment type, for future use to support various payment types.
        if (paymentRequest.getOrderId() == null &&
                (paymentRequest.getPaymentType() == PaymentType.ORDER_PAYMENT) ||
                (paymentRequest.getPaymentType() == PaymentType.REFUND)
                 ) {
            throw new PaymentProcessingException("Order ID is required for order payments",gateway,PaymentErrorCode.INVALID_REQUEST);
        }

        try {
            PaymentGateway paymentGateway = factory.getGateway(gateway);
            String link = paymentGateway.generatePaymentLink(paymentRequest);
            return link;//this returns "Payment link for the requested order"
        } catch (PaymentProcessingException ex) {
            throw ex; // already wrapped with code, no need to re-wrap
        } catch (Exception ex) {
            // Wrap ANY exception (StripeException, NullPointer, etc.).This is a fallback, per my Architecture.
            throw new PaymentProcessingException("Failed to process payment for gateway: " + gateway, gateway, PaymentErrorCode.UNKNOWN_ERROR);
        }
    }
}
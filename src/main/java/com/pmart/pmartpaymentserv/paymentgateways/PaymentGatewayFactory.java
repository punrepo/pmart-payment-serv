package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
    This is a  central point to choose which payment provider (Stripe, PayPal, Razorpay, etc.) to use at runtime,
    based on a key like "stripe" or "paypal".

 */
@Configuration
public class PaymentGatewayFactory {
    private final Map<String, PaymentGateway> gateways;

    @Autowired
    public PaymentGatewayFactory(List<PaymentGateway> gatewayList) {
        //Spring automatically injects all beans that implement PaymentGateway into this list.

        this.gateways = gatewayList.stream()
                .collect(Collectors.toMap(
                        g -> g.getClass().getAnnotation(Service.class).value(),
                        g -> g
                ));
    }

    public PaymentGateway getGateway(String gatewayType) {
        PaymentGateway gateway = gateways.get(gatewayType.toLowerCase());
        if (gateway == null) {
            throw new IllegalArgumentException("Unsupported payment gateway: " + gatewayType);
        }

        if (!gateways.containsKey(gatewayType.toLowerCase())) {
            throw new PaymentProcessingException(
                    "Payment gateway not supported: " + gatewayType,
                    gatewayType,
                    PaymentErrorCode.GATEWAY_NOT_FOUND
            );
        }

        return gateway;
    }
}
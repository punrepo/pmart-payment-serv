package com.pmart.pmartpaymentserv.paymentgateways;

import org.springframework.stereotype.Service;

@Service("stripe")
public class StripePaymentGateway implements PaymentGateway {

    @Override
    public String generatePaymentLink() {
        return "";
    }
}
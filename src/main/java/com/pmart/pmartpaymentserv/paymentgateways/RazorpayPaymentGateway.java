package com.pmart.pmartpaymentserv.paymentgateways;

import org.springframework.stereotype.Service;

@Service("razorpay")
public class RazorpayPaymentGateway implements PaymentGateway{
    @Override
    public String generatePaymentLink() {
        return "";
    }
}

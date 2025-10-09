package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import org.springframework.stereotype.Service;

@Service("paypal")
public class PayPalPaymentGateway implements PaymentGateway{
    @Override
    public String generatePaymentLink(PaymentRequestDTO paymentRequest) {
        return "";
    }
}


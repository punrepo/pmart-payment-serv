package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import org.springframework.stereotype.Service;

@Service("razorpay")
public class RazorpayPaymentGateway implements PaymentGateway{
    @Override
    public String generatePaymentLink(PaymentRequestDTO paymentRequest) {
        return "";
    }
}

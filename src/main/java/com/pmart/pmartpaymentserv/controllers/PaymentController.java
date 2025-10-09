package com.pmart.pmartpaymentserv.controllers;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.services.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments/v1")
public class PaymentController {
    PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public String initiatePayment(@RequestParam String gateway,
                                  @RequestBody PaymentRequestDTO paymentRequest){
        return "Payment link :" + paymentService.generatePaymentLink(gateway, paymentRequest);
    }
}

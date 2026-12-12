package com.mahzad.saga.payment_service.controller;

import com.mahzad.saga.payment_service.dto.PaymentRequest;
import com.mahzad.saga.payment_service.dto.RefundRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping()
    public String pay(@RequestBody PaymentRequest paymentRequest)
    {
        System.out.println("Payment request received: " + paymentRequest.amount());
        return "Payment Successful";
    }

    @RequestMapping("/refund")
    public String refund(@RequestBody RefundRequest refundRequest)
    {
        System.out.println("Refund amount: " + refundRequest.amount());
        return "Refund Successful";
    }
}

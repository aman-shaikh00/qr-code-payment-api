package com.qrpayment.controller;

import com.qrpayment.dto.PaymentRequest;
import com.qrpayment.entity.Payment;
import com.qrpayment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public Payment pay(
            @RequestBody PaymentRequest request) {

        return paymentService.makePayment(request);
    }

    @GetMapping
    public List<Payment> getPayments() {

        return paymentService.getPayments();
    }
}
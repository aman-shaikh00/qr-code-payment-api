package com.qrpayment.service;

import com.qrpayment.dto.PaymentRequest;
import com.qrpayment.entity.Payment;
import com.qrpayment.entity.PaymentStatus;
import com.qrpayment.entity.QRCode;
import com.qrpayment.repository.PaymentRepository;
import com.qrpayment.repository.QRCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final QRCodeRepository qrRepository;

    public Payment makePayment(
            PaymentRequest request) {

        QRCode qr =
                qrRepository.findByUuid(
                                request.getUuid())
                        .orElseThrow();

        if (!qr.getActive()) {
            throw new RuntimeException(
                    "QR Code is inactive");
        }

        Payment payment =
                Payment.builder()
                        .payerName(request.getPayerName())
                        .amount(request.getAmount())
                        .paymentTime(LocalDateTime.now())
                        .status(PaymentStatus.SUCCESS)
                        .qrCode(qr)
                        .build();

        return paymentRepository.save(payment);
    }

    public List<Payment> getPayments() {
        return paymentRepository.findAll();
    }
}
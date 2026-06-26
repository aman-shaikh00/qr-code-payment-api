package com.qrpayment.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {

    private String uuid;
    private String payerName;
    private BigDecimal amount;
}
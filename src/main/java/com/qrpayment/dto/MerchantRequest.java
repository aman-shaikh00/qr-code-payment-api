package com.qrpayment.dto;

import lombok.Data;

@Data
public class MerchantRequest {

    private String businessName;
    private String email;
    private String upiId;
}
package com.qrpayment.controller;

import com.qrpayment.dto.MerchantRequest;
import com.qrpayment.entity.Merchant;
import com.qrpayment.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping
    public Merchant createMerchant(
            @RequestBody MerchantRequest request) {

        return merchantService.createMerchant(request);
    }

    @GetMapping
    public List<Merchant> getMerchants() {

        return merchantService.getMerchants();
    }
}
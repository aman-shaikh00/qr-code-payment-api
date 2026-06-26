package com.qrpayment.service;

import com.qrpayment.dto.MerchantRequest;
import com.qrpayment.entity.Merchant;
import com.qrpayment.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public Merchant createMerchant(
            MerchantRequest request) {

        Merchant merchant =
                Merchant.builder()
                        .businessName(request.getBusinessName())
                        .email(request.getEmail())
                        .upiId(request.getUpiId())
                        .build();

        return merchantRepository.save(merchant);
    }

    public List<Merchant> getMerchants() {
        return merchantRepository.findAll();
    }
}
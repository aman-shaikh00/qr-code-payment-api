package com.qrpayment.service;

import com.qrpayment.dto.QRCodeRequest;
import com.qrpayment.entity.Merchant;
import com.qrpayment.entity.QRCode;
import com.qrpayment.repository.MerchantRepository;
import com.qrpayment.repository.QRCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QRCodeService {

    private final QRCodeRepository qrRepository;
    private final MerchantRepository merchantRepository;

    public QRCode generateQR(
            QRCodeRequest request) {

        Merchant merchant =
                merchantRepository.findById(
                                request.getMerchantId())
                        .orElseThrow();

        QRCode qr =
                QRCode.builder()
                        .merchant(merchant)
                        .uuid(UUID.randomUUID().toString())
                        .createdAt(LocalDateTime.now())
                        .active(true)
                        .build();

        return qrRepository.save(qr);
    }

    public QRCode getByUUID(String uuid) {

        return qrRepository.findByUuid(uuid)
                .orElseThrow();
    }
}
package com.qrpayment.controller;

import com.qrpayment.dto.QRCodeRequest;
import com.qrpayment.entity.QRCode;
import com.qrpayment.service.QRCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/qrcode")
@RequiredArgsConstructor
public class QRCodeController {

    private final QRCodeService qrCodeService;

    @PostMapping
    public QRCode generateQR(
            @RequestBody QRCodeRequest request) {

        return qrCodeService.generateQR(request);
    }

    @GetMapping("/{uuid}")
    public QRCode getQR(
            @PathVariable String uuid) {

        return qrCodeService.getByUUID(uuid);
    }
}
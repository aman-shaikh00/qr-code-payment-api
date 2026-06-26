package com.qrpayment.repository;

import com.qrpayment.entity.QRCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QRCodeRepository
        extends JpaRepository<QRCode, Long> {

    Optional<QRCode> findByUuid(String uuid);
}
package com.qrpayment.repository;

import com.qrpayment.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository
        extends JpaRepository<Merchant, Long> {
}
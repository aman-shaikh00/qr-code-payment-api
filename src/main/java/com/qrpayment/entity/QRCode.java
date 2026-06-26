package com.qrpayment.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;

@Entity
@Table(name = "qr_codes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QRCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uuid;

    private LocalDateTime createdAt;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;
    @JsonIgnore
    @OneToMany(mappedBy = "qrCode")
    private java.util.List<Payment> payments;
}
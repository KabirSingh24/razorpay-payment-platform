package com.prod_backend.razorpay.vault.entity;

import com.prod_backend.razorpay.common.entity.BaseEntity;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vault_card")
public class VaultCard extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "encrypted_pan",nullable = false)
    private byte[] encryptedPan;

    @Column(name = "encrypted_dek",nullable = false)
    private byte[] encryptedDek;

    @Column(name = "last_four",nullable = false,length = 4)
    private String lastFour;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false,length = 6)
    private String bin;

    @Column(name = "expiry_month",nullable = false)
    private String expiryMonth;

    @Column(name = "expiry_year",nullable = false)
    private String expiryYear;

    @Column(nullable = false)
    private String cardHolderName;

    private LocalDateTime deletedAt;
}

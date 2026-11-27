package com.prod_backend.razorpay.merchant.entity;


import com.prod_backend.razorpay.common.entity.BaseEntity;
import com.prod_backend.razorpay.common.enums.BusinessType;
import com.prod_backend.razorpay.common.enums.MerchantStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "merchant",
        indexes = {
                @Index(name = "idx_merchant_status",columnList = "status"),
        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Merchant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(unique = true , nullable = false)
    private String email;

    private String contactNumber;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private BusinessType businessType;

    @Column(length = 100)
    private  String businessName;

    @Column(length = 200)
    private  String websiteUrl;

    @Enumerated(EnumType.STRING)
    @Column(length = 200, nullable = false)
    private MerchantStatus status = MerchantStatus.PENDING_KYC;

    @Column(length = 20)
    private String gst_id;

    @Column(length = 20)
    private String pan;

    @Column(length = 200)
    private String settlement_bank_account;

    @Column(length = 20)
    private String settlement_ifsc;

    @Column(length = 200)
    private String getSettlement_account_holder_name;
}

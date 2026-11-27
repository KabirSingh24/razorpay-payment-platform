package com.prod_backend.razorpay.merchant.entity;

import com.prod_backend.razorpay.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "merchnat_webhook_config",
        indexes = {
                @Index(name = "idx_webhook_merchant_id",columnList = "merchant_id,enabled"),
        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MerchantWebhookConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id",nullable = false)
    private Merchant merchant;

    @Column(name = "target_url",nullable = false,length =500 )
    private String targetUrl;

    @Column(length = 255,name = "event_type_filter")
    private String eventTypes;

    @Column(nullable = false)
    private boolean enabled = true;

    @Column(name = "webhook_secret",length = 255)
    private String webhookSecretHash;

  /*  @Column(name = "created_at")
    private LocalDateTime createdAt;*/
}

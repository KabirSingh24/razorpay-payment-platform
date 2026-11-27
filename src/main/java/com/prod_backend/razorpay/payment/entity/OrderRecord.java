package com.prod_backend.razorpay.payment.entity;

import com.prod_backend.razorpay.common.entity.BaseEntity;
import com.prod_backend.razorpay.common.entity.Money;
import com.prod_backend.razorpay.common.enums.BusinessType;
import com.prod_backend.razorpay.common.enums.MerchantStatus;
import com.prod_backend.razorpay.common.enums.OrderStatus;
import com.prod_backend.razorpay.merchant.entity.Merchant;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.util.JSONPObject;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "order_record",
        indexes = {
                @Index(name = "idx_order_id_merchant_id",columnList = "id, merchant_id"),
                @Index(name = "idx_order_merchant_id",columnList = "merchant_id"),

        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(name = "merchant_id", nullable = false)
    private UUID merchantId;

//    @Column(nullable = false, length = 200)
//    private String idempotencyKey;

    @Embedded
    private Money amount;

    @Column(length = 100)
    private String receipt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus orderStatus= OrderStatus.CREATED;

    @Column(nullable = false)
    @Builder.Default
    private Integer attempts=0;

    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> notes;

    @Column(nullable = false)
    private LocalDateTime expiresAt;
}

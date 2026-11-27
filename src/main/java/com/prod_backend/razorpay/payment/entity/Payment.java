package com.prod_backend.razorpay.payment.entity;


import com.fasterxml.jackson.annotation.JsonTypeId;
import com.prod_backend.razorpay.common.entity.BaseEntity;
import com.prod_backend.razorpay.common.entity.Money;
import com.prod_backend.razorpay.common.enums.PaymentMethod;
import com.prod_backend.razorpay.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.SQLType;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "payment",
        indexes = {
                @Index(name = "idx_order_id",columnList = "order_id"),
                @Index(name = "idx_payment_merchant_id",columnList = "merchant_id"),

        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(nullable = false,name = "order_id")
    private OrderRecord order;

    @Column(nullable = false)
    private UUID merchantId;

    @Embedded
    private Money amount;

    @Column(nullable = false,length = 100)
    private String idempotencyKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 30)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 30)
    private PaymentMethod method;

    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "jsonb",name = "method_details")
    private Map<String , Object> methodDetails ;

    @Column(length = 100)
    private String bankReference;

    @Column(length = 100)
    private String processorReference;

    @Column(length = 100)
    private String errorCode;

    @Column(length = 255)
    private String errorDescription;

    private LocalDateTime authorizeAt;

    private LocalDateTime captureAt;

    private LocalDateTime failureAt;

    private LocalDateTime refundedAt;

    private LocalDateTime settledAt;
}

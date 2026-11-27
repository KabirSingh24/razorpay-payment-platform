package com.prod_backend.razorpay.payment.entity;


import com.prod_backend.razorpay.common.entity.BaseEntity;
import com.prod_backend.razorpay.common.entity.Money;
import com.prod_backend.razorpay.common.enums.RefundStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "refund")
public class Refund extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "payment_id",nullable = false)
    private Payment payment;

    @Column(name = "merchant_id",nullable = false)
    private UUID merchantId;

    @Embedded
    private Money amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "refund_status",nullable = false)
    private RefundStatus status= RefundStatus.PENDING;

    @Column(length = 100)
    private String bankReference ;

    @Column(length = 100)
    private String errorCode ;

    @Column(length = 500)
    private String errorDescription ;

    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> notes;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;

//    @Column(name = "created_at")
//    private LocalDateTime createdAt;
}

package com.prod_backend.razorpay.operations.entity;

import com.prod_backend.razorpay.common.entity.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "settlement_payment")
public class SettlementPayment extends BaseEntity {


    @EmbeddedId
    private SettlementPaymentId id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @MapsId("settlementId")
    @JoinColumn(name = "settlement_id",nullable = false)
    private Settlement settlement;

}

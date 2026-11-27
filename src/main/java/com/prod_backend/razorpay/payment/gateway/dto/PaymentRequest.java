package com.prod_backend.razorpay.payment.gateway.dto;

import com.prod_backend.razorpay.common.entity.Money;
import com.prod_backend.razorpay.common.enums.PaymentMethod;

import java.util.Map;
import java.util.UUID;

public record PaymentRequest(
        UUID Id,
        UUID orderId,
        UUID merchantId,
        Money amount,
        PaymentMethod method,
        Map<String , Object> methodDetails
) {
}

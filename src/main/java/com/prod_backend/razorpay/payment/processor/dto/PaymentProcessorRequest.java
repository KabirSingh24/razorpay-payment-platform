package com.prod_backend.razorpay.payment.processor.dto;

import com.prod_backend.razorpay.common.entity.Money;
import com.prod_backend.razorpay.common.enums.PaymentMethod;

import java.util.Map;

public record PaymentProcessorRequest(
        PaymentMethod method,
        Money amount,
        Map<String , Object> methodDetails
) {


}

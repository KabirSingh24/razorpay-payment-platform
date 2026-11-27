package com.prod_backend.razorpay.payment.processor.strategy;

import com.prod_backend.razorpay.payment.processor.dto.PaymentProcessorResponse;
import com.prod_backend.razorpay.payment.processor.PaymentProcessor;
import com.prod_backend.razorpay.payment.processor.dto.PaymentProcessorRequest;

public class NetBankingPaymentProcessor implements PaymentProcessor {




    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        return null;
    }
}
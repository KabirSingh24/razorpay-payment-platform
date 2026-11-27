package com.prod_backend.razorpay.payment.processor;

import com.prod_backend.razorpay.payment.processor.dto.PaymentProcessorResponse;
import com.prod_backend.razorpay.payment.processor.dto.PaymentProcessorRequest;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);
}

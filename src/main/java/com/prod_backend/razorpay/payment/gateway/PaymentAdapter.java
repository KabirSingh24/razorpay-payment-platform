package com.prod_backend.razorpay.payment.gateway;

import com.prod_backend.razorpay.payment.gateway.dto.PaymentRequest;
import com.prod_backend.razorpay.payment.gateway.dto.PaymentResult;

public interface PaymentAdapter {

    PaymentResult initiate(PaymentRequest request);
}

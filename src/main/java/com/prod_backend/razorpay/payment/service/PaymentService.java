package com.prod_backend.razorpay.payment.service;

import com.prod_backend.razorpay.payment.dto.request.PaymentInitRequest;
import com.prod_backend.razorpay.payment.dto.response.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse initiate(UUID merchantId, PaymentInitRequest request);
}

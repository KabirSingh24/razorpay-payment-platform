package com.prod_backend.razorpay.payment.gateway.adapter;

import com.prod_backend.razorpay.payment.gateway.PaymentAdapter;
import com.prod_backend.razorpay.payment.gateway.dto.PaymentRequest;
import com.prod_backend.razorpay.payment.gateway.dto.PaymentResult;

public class UPIPaymentAdapter implements PaymentAdapter {

    @Override
    public PaymentResult initiate(PaymentRequest request) {
        return null;
    }
}

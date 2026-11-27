package com.prod_backend.razorpay.merchant.service;

import com.prod_backend.razorpay.merchant.dto.reponse.MerchantResponse;
import com.prod_backend.razorpay.merchant.dto.request.MerchantSignupRequest;
import jakarta.validation.Valid;

public interface AuthService {
    MerchantResponse signup(@Valid MerchantSignupRequest request);
}

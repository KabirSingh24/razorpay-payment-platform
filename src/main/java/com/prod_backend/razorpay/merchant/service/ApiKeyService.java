package com.prod_backend.razorpay.merchant.service;


import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyCreateResponse;
import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyResponse;
import com.prod_backend.razorpay.merchant.dto.request.CreateApiKeyRequest;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {


    ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request);

    List<ApiKeyResponse> listByMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}

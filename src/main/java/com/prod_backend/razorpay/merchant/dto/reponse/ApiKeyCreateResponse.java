package com.prod_backend.razorpay.merchant.dto.reponse;

import com.prod_backend.razorpay.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String keySecret,
        Environment environment
) {
}

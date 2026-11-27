package com.prod_backend.razorpay.merchant.dto.request;

import com.prod_backend.razorpay.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}

package com.prod_backend.razorpay.merchant.dto.reponse;

import com.prod_backend.razorpay.common.enums.Environment;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.UUID;

public record ApiKeyResponse(
        UUID id,
        String keyId,
        Environment environment,
        boolean enabled,
        LocalDateTime lastUsedAt,
        LocalDateTime createdAt
) {

}

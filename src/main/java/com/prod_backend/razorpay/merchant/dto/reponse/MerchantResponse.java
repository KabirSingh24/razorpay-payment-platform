package com.prod_backend.razorpay.merchant.dto.reponse;

import com.prod_backend.razorpay.common.enums.BusinessType;
import com.prod_backend.razorpay.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}

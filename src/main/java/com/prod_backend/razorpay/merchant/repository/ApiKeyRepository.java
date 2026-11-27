package com.prod_backend.razorpay.merchant.repository;

import com.prod_backend.razorpay.merchant.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public interface ApiKeyRepository extends JpaRepository<ApiKey, UUID> {

    //Why this _ in Merchant_Id so this is the rule of hibernate if you have class inside the class
    List<ApiKey> findByMerchant_Id(UUID merchantId);
}

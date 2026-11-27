package com.prod_backend.razorpay.merchant.service.impl;


import com.prod_backend.razorpay.common.exception.ResourceNotFoundException;
import com.prod_backend.razorpay.common.util.RandomizerUtil;
import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyCreateResponse;
import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyResponse;
import com.prod_backend.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.prod_backend.razorpay.merchant.entity.ApiKey;
import com.prod_backend.razorpay.merchant.entity.Merchant;
import com.prod_backend.razorpay.merchant.mapper.ApiKeyMapper;
import com.prod_backend.razorpay.merchant.repository.ApiKeyRepository;
import com.prod_backend.razorpay.merchant.repository.MerchantRepository;
import com.prod_backend.razorpay.merchant.service.ApiKeyService;
import jakarta.annotation.Nullable;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ApiKeyServiceImpl implements ApiKeyService{

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;

    private final ApiKeyMapper apiKeyMapper;

    @Override
    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant=merchantRepository.findById(merchantId).orElseThrow(()-> new ResourceNotFoundException("merchant",merchantId));

        String keyId="rzp_"+request.environment().name().toLowerCase()+"_"+ RandomizerUtil.randomBase64(24);
        String rawSecret=RandomizerUtil.randomBase64(40);

        ApiKey apiKey=ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .environment(request.environment())
                .keySecretHash(rawSecret)
                .build();

        apiKey=apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(),keyId,rawSecret,request.environment());
    }

    @Override
    public List<ApiKeyResponse> listByMerchant(UUID merchantId) {
        return apiKeyMapper.toResponseList(apiKeyRepository.findByMerchant_Id(merchantId));
    }

    @Override
    @Transactional
    public void revoke(UUID merchantId, UUID keyId) {
        ApiKey apiKey=apiKeyRepository.findById(keyId)
                .filter(k->k.getMerchant().equals(merchantId))
                .orElseThrow(()-> new ResourceNotFoundException("ApiKey",keyId));

        apiKey.setEnabled(false);
        apiKeyRepository.save(apiKey);
    }

    @Override
    @Transactional
    public @Nullable ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId) {
        ApiKey apiKey=apiKeyRepository.findById(keyId)
                .filter(k->k.getMerchant().getId().equals(merchantId))
                .orElseThrow(()-> new ResourceNotFoundException("ApiKey",keyId));

        if(!apiKey.isEnabled()) throw new RuntimeException("Cannot rotate a disabled Key");

        String newRawSecret=RandomizerUtil.randomBase64(40);

        apiKey.setPreviousKeySecretHash(apiKey.getKeySecretHash());
        apiKey.setKeySecretHash(newRawSecret);
        apiKey.setRotated_at(LocalDateTime.now());
        apiKey.setGrace_period_expires_at(LocalDateTime.now().plusHours(24));
        apiKey=apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(),apiKey.getKeyId(),newRawSecret,apiKey.getEnvironment());
    }


}

package com.prod_backend.razorpay.merchant.service.impl;

import com.prod_backend.razorpay.common.enums.MerchantStatus;
import com.prod_backend.razorpay.common.enums.UserRole;
import com.prod_backend.razorpay.common.exception.DuplicateResourceException;
import com.prod_backend.razorpay.merchant.dto.reponse.MerchantResponse;
import com.prod_backend.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.prod_backend.razorpay.merchant.entity.AppUser;
import com.prod_backend.razorpay.merchant.entity.Merchant;
import com.prod_backend.razorpay.merchant.mapper.MerchantMapper;
import com.prod_backend.razorpay.merchant.repository.AppUserRepository;
import com.prod_backend.razorpay.merchant.repository.MerchantRepository;
import com.prod_backend.razorpay.merchant.service.AuthService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;

    private final MerchantMapper merchantMapper;

    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email())){
            throw new DuplicateResourceException("DUPLICATE_MERCHANT","Merchant with email already exists: "+request.email());
        }
        Merchant merchant=merchantMapper.toEntityFromSignupRequest(request);
        merchant.setStatus(MerchantStatus.PENDING_KYC);

        merchant=merchantRepository.save(merchant);


        AppUser appUser=AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password())
                .role(UserRole.OWNER)
                .build();

        appUser=appUserRepository.save(appUser);

        return merchantMapper.toResponse(merchant);

    }
}

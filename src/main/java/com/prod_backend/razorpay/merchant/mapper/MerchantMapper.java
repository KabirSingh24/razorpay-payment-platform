package com.prod_backend.razorpay.merchant.mapper;


import com.prod_backend.razorpay.merchant.dto.reponse.MerchantResponse;
import com.prod_backend.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.prod_backend.razorpay.merchant.entity.Merchant;
import org.mapstruct.ConditionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {


    Merchant toEntityFromSignupRequest(MerchantSignupRequest merchantSignupRequest);

    @Mapping(target="merchantStatus",source="status")
    MerchantResponse toResponse(Merchant merchant);
}

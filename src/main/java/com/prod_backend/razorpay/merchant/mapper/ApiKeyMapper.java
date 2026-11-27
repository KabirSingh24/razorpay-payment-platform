package com.prod_backend.razorpay.merchant.mapper;


import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyCreateResponse;
import com.prod_backend.razorpay.merchant.dto.reponse.ApiKeyResponse;
import com.prod_backend.razorpay.merchant.entity.ApiKey;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {

    @Mapping(target="keySecret",source="keySecretHash")
    ApiKeyCreateResponse toResponse(ApiKey apiKey);

    @Mapping(target="lastUsedAt",source="last_used_at")
    List<ApiKeyResponse> toResponseList(List<ApiKey> apiKeyList);
}

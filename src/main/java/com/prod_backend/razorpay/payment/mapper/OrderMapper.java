package com.prod_backend.razorpay.payment.mapper;

import com.prod_backend.razorpay.payment.dto.response.OrderResponse;
import com.prod_backend.razorpay.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {


    @Mapping(target = "status",source = "orderStatus")
    OrderResponse toResponse(OrderRecord orderRecord);
}

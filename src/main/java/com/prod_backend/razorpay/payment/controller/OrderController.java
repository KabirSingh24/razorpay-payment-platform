package com.prod_backend.razorpay.payment.controller;


import com.prod_backend.razorpay.common.enums.OrderStatus;
import com.prod_backend.razorpay.payment.dto.request.CreateOrderRequest;
import com.prod_backend.razorpay.payment.dto.response.OrderResponse;
import com.prod_backend.razorpay.payment.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    UUID merchantId= UUID.fromString("af566c30-20a6-4a29-917b-39ecbcebcfe5");

    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid CreateOrderRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                orderService.create(merchantId,request)
        );
    }


}

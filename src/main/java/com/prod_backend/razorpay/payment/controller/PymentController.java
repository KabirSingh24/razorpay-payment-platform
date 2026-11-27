package com.prod_backend.razorpay.payment.controller;


import com.prod_backend.razorpay.payment.dto.request.PaymentInitRequest;
import com.prod_backend.razorpay.payment.dto.response.PaymentResponse;
import com.prod_backend.razorpay.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequestMapping("/v1/payments")
@RequiredArgsConstructor
@RestController
public class PymentController {

    private final PaymentService paymentService;

    UUID merchantId= UUID.fromString("af566c30-20a6-4a29-917b-39ecbcebcfe5");

    public ResponseEntity<PaymentResponse> initiate(@Valid @RequestBody PaymentInitRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.initiate(merchantId,request));
    }
}

package com.prod_backend.razorpay.payment.dto.request;

import com.prod_backend.razorpay.common.entity.Money;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.Map;

public record CreateOrderRequest(

        @NotNull(message = "Amount is required")
        Money amount,

        @Size(max = 300)
        String receipt, // this is the merchant order id user go to zara web and order something which will create the order id in  merchant which sends in our system (Payment System "RazorPay") and send that id as a receipt

        Map<String ,Object> notes,

        LocalDateTime expiresAt
) {
}

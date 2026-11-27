package com.prod_backend.razorpay.payment.config;


import com.prod_backend.razorpay.common.enums.PaymentMethod;
import com.prod_backend.razorpay.payment.gateway.PaymentAdapter;
import com.prod_backend.razorpay.payment.gateway.adapter.CardPaymentAdapter;
import com.prod_backend.razorpay.payment.gateway.adapter.NetBankingAdapter;
import com.prod_backend.razorpay.payment.gateway.adapter.UPIPaymentAdapter;
import com.prod_backend.razorpay.payment.gateway.dto.PaymentRequest;
import com.prod_backend.razorpay.payment.mapper.PaymentMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class PaymentAdapterConfig {


    @Bean
    public Map<PaymentMethod, PaymentAdapter> paymentAdapterMap(PaymentRequest request){
        return Map.of(
                PaymentMethod.CARD, new CardPaymentAdapter(),
                PaymentMethod.NETBANKING,  new NetBankingAdapter(),
                PaymentMethod.UPI , new UPIPaymentAdapter()
        );
    }
}

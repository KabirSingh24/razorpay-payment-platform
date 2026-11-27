package com.prod_backend.razorpay.payment.service.impl;

import com.prod_backend.razorpay.common.enums.OrderStatus;
import com.prod_backend.razorpay.common.exception.BusinessRuleViolationException;
import com.prod_backend.razorpay.common.exception.DuplicateResourceException;
import com.prod_backend.razorpay.common.exception.ResourceNotFoundException;
import com.prod_backend.razorpay.payment.dto.request.CreateOrderRequest;
import com.prod_backend.razorpay.payment.dto.response.OrderResponse;
import com.prod_backend.razorpay.payment.dto.response.PaymentResponse;
import com.prod_backend.razorpay.payment.entity.OrderRecord;
import com.prod_backend.razorpay.payment.entity.Payment;
import com.prod_backend.razorpay.payment.mapper.OrderMapper;
import com.prod_backend.razorpay.payment.mapper.PaymentMapper;
import com.prod_backend.razorpay.payment.repository.OrderRepository;
import com.prod_backend.razorpay.payment.repository.PaymentRepository;
import com.prod_backend.razorpay.payment.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final OrderMapper orderMapper;

    @Value("${payment.order.default-order-expiry-minutes:30}")
    private int defaultOrderExpiryMinutes;


    @Override
    @Transactional
    public OrderResponse create(UUID merchantId, CreateOrderRequest request) {
        if(request.receipt() != null && orderRepository.existsByMerchantIdAndReceipt(merchantId,request.receipt())){
            throw new DuplicateResourceException("ORDER_RECEIPT_DUPLICATE","Order with receipt already exists: "+request.receipt());
        }

        OrderRecord order=OrderRecord.builder()
                .notes(request.notes())
                .orderStatus(OrderStatus.CREATED)
                .receipt(request.receipt())
                .amount(request.amount())
                .merchantId(merchantId)
                .expiresAt(request.expiresAt() != null ? request.expiresAt() : LocalDateTime.now().plusMinutes(defaultOrderExpiryMinutes))
                .build();


        order = orderRepository.save(order);

        //TODO:     publish kafka event that order is created

//        return new OrderResponse(order.getId(),
//                order.getMerchantId(),order.getReceipt(),order.getAmount(),order.getOrderStatus(),
//                order.getAttempts(),order.getNotes(),order.getExpiresAt(),null);

        return orderMapper.toResponse(order);
    }

    @Override
    public OrderResponse getById(UUID merchantId, UUID orderId) {
        OrderRecord order = orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("Order",orderId));

        return orderMapper.toResponse(order);
    }

    @Override
    public OrderResponse cancel(UUID merchantId, UUID orderId) {
        OrderRecord order=orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("Order",orderId));

        if(order.getOrderStatus()==OrderStatus.CANCELLED || order.getOrderStatus() == OrderStatus.PAID){
            throw new BusinessRuleViolationException("ORDER_CANNOT_CANCLE",
                    "Cannot cancel order with status: "+order.getOrderStatus().name());
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        order=orderRepository.save(order);

        return orderMapper.toResponse(order);
    }

    @Override
    public List<PaymentResponse> listPayments(UUID merchantId, UUID orderId) {
        OrderRecord order=orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("Order",orderId));

        List<Payment> paymentList=paymentRepository.findByOrder_Id(orderId);

//        return paymentList.stream().map(
//                payment -> paymentMapper.toResponse(payment)
//        ).collect(Collectors.toList());

        return paymentMapper.toResponseList(paymentList);
    }
}

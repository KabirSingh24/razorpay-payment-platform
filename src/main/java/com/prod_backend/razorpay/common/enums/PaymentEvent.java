package com.prod_backend.razorpay.common.enums;

public enum PaymentEvent {

    AUTHORIZATION_ATTEMPT,
    AUTHORIZATION_SUCCESS,
    AUTHORIZATION_FAIL,
    CAPTURE_REQUEST,
    CAPTURE_SUCCESS,
    CAPTURE_FAIL,
    CAPTURE_TIMEOUT,
    REFUND_INIT,
    REFUND_COMPLETE,
    SETTLE,
    CANCEL
}

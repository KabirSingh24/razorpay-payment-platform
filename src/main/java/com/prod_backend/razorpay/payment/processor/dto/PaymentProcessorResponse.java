package com.prod_backend.razorpay.payment.processor.dto;



// NOTES: this is the interface which used by only pending,success and failure class and no other class can use this interface so we used Sealed Class or ("Interface")
public sealed interface PaymentProcessorResponse permits
        PaymentProcessorResponse.Pending,
        PaymentProcessorResponse.Success,
        PaymentProcessorResponse.Failure

    {

    record Pending(String processorReference) implements PaymentProcessorResponse{}


    record Success(String processorReference,String bankReference) implements PaymentProcessorResponse {}



    record Failure( String errorCode, String errorDescription)implements PaymentProcessorResponse {}
}

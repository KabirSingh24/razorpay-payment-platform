package com.prod_backend.razorpay.common.exception;


import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException{

    private final String resourceName; // Telling us what "Resource Not Found" you're getting the Merchant is not found or what ?
    private final Object identifier; // In that case resource will be "Merchant" and identifier will be ID

    public ResourceNotFoundException(String resourceName, Object identifier) {
        this.resourceName = resourceName;
        this.identifier = identifier;
    }

}

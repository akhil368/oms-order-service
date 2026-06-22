package com.oms.orderservice.exception;

// -------------------------------------------------------
// Custom Exception
// -------------------------------------------------------
// Always use custom exceptions instead of generic ones.
// It makes your error handling clear and gives you control
// over HTTP status codes. Interview best practice.
// -------------------------------------------------------

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}

package com.mahzad.saga.order_service.dto;

public record PaymentRequest(Long productId,
                             double amount) {
}

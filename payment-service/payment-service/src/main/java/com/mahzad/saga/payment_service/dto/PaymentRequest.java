package com.mahzad.saga.payment_service.dto;

public record PaymentRequest(Long productId, double amount) {
}

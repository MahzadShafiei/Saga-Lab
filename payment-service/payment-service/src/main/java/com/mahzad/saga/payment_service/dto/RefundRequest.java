package com.mahzad.saga.payment_service.dto;

public record RefundRequest(Long productId, double amount) {
}

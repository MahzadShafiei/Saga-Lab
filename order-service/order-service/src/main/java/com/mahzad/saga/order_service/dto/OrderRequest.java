package com.mahzad.saga.order_service.dto;

public record OrderRequest(Long productId, int quantity, double amount) {
}

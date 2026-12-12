package com.mahzad.saga.order_service.dto;

public record RefundRequest(Long productId,
                            double amount) {
}

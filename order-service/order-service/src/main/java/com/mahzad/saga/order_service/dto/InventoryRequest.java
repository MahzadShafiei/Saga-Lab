package com.mahzad.saga.order_service.dto;

public record InventoryRequest(Long productId,
                               int quantity) {
}

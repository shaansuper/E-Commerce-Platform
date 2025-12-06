package com.avishek.EcommerceBackEnd.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}

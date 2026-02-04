package br.com.dio.OrderManagementAPI.api.dto;

import java.math.BigDecimal;

public record OrderItemDto(
        String productId, Integer quantity, BigDecimal price) {
}

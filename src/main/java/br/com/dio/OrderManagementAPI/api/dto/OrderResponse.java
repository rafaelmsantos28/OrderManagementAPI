package br.com.dio.OrderManagementAPI.api.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id, BigDecimal total, String status, List<OrderItemDto> items) {
}

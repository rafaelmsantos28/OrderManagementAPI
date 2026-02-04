package br.com.dio.OrderManagementAPI.api.dto;

import java.util.List;
import java.util.UUID;

public record CreateOrderRequest(
        List<OrderItemDto> items, UUID customerId) {
}

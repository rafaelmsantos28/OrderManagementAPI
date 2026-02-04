package br.com.dio.OrderManagementAPI.domain.event;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public record OrderPaidEvent(Order order) {
}

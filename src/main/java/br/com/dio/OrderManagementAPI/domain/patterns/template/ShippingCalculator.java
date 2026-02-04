package br.com.dio.OrderManagementAPI.domain.patterns.template;

import br.com.dio.OrderManagementAPI.domain.model.Order;

import java.math.BigDecimal;

public abstract class ShippingCalculator {
    public final BigDecimal calculate(Order order) {
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Pedido vazio não tem frete");
        }

        BigDecimal basicCost = calculateBasicCost(order);
        BigDecimal discount = calculateDiscount(order);

        return basicCost.subtract(discount).max(BigDecimal.ZERO);
    }

    protected abstract BigDecimal calculateBasicCost(Order order);

    protected BigDecimal calculateDiscount(Order order) {
        return BigDecimal.ZERO;
    }
}

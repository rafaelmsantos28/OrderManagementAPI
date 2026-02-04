package br.com.dio.OrderManagementAPI.domain.patterns.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {
    void processPayment(BigDecimal amount);
}

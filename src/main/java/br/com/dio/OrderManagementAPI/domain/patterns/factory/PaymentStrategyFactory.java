package br.com.dio.OrderManagementAPI.domain.patterns.factory;

import br.com.dio.OrderManagementAPI.domain.patterns.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

@Component
public class PaymentStrategyFactory {
    private final Map<String, PaymentStrategy> strategies;

    public PaymentStrategyFactory(Map<String, PaymentStrategy> strategies) {
        this.strategies = strategies;
    }

    public PaymentStrategy getStrategy(String paymentType) {
        return Optional.ofNullable(strategies.get(paymentType))
                .orElseThrow(() -> new IllegalArgumentException("Método de pagamento inválido: " + paymentType));
    }
}

package br.com.dio.OrderManagementAPI.domain.patterns.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("CREDIT_CARD")
public class CreditCardStrategy implements PaymentStrategy{
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("Validando limite e cobrando cartão: R$ " + amount);
    }
}

package br.com.dio.OrderManagementAPI.domain.patterns.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("PIX")
public class PixStrategy implements PaymentStrategy{
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("Gerando QR Code PIX no valor de: R$ " + amount);
    }
}

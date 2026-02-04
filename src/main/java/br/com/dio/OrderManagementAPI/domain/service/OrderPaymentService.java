package br.com.dio.OrderManagementAPI.domain.service;

import br.com.dio.OrderManagementAPI.domain.event.OrderPaidEvent;
import br.com.dio.OrderManagementAPI.domain.model.Order;
import br.com.dio.OrderManagementAPI.domain.patterns.factory.PaymentStrategyFactory;
import br.com.dio.OrderManagementAPI.infraestructure.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderPaymentService {
    private final OrderRepository orderRepository;
    private final PaymentStrategyFactory paymentFactory;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public void payOrder(UUID orderId, String paymentMethod) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        var strategy = paymentFactory.getStrategy(paymentMethod);
        strategy.processPayment(order.getTotal());

        order.pay();
        orderRepository.save(order);
        eventPublisher.publishEvent(new OrderPaidEvent(order));
    }
}

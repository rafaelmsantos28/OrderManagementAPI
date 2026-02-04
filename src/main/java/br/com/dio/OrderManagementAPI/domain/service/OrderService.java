package br.com.dio.OrderManagementAPI.domain.service;

import br.com.dio.OrderManagementAPI.api.dto.CreateOrderRequest;
import br.com.dio.OrderManagementAPI.domain.model.Order;
import br.com.dio.OrderManagementAPI.domain.model.OrderItem;
import br.com.dio.OrderManagementAPI.domain.patterns.template.ShippingCalculator;
import br.com.dio.OrderManagementAPI.infraestructure.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final Map<String, ShippingCalculator> shippingCalculators;

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Order order = Order.builder()
                .build();

        request.items().forEach(itemDto -> {
            OrderItem item = OrderItem.builder()
                    .productId(itemDto.productId())
                    .quantity(itemDto.quantity())
                    .price(itemDto.price())
                    .build();

            order.addItem(item);
        });

        return repository.save(order);
    }

    @Transactional
    public void shipOrder(UUID id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        order.ship();
        repository.save(order);
    }

    @Transactional
    public void deliverOrder(UUID id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        order.deliver();
        repository.save(order);
    }

    @Transactional
    public void cancelOrder(UUID id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        order.cancel();

        repository.save(order);
    }

    public BigDecimal calculateShipping(UUID id, String shippingType) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        ShippingCalculator calculator = shippingCalculators.get(shippingType.toUpperCase());

        if (calculator == null) {
            throw new IllegalArgumentException("Tipo de frete inválido: " + shippingType);
        }

        return calculator.calculate(order);
    }
}

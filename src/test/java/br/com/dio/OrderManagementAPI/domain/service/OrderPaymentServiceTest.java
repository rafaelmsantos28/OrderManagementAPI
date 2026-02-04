package br.com.dio.OrderManagementAPI.domain.service;

import br.com.dio.OrderManagementAPI.domain.event.OrderPaidEvent;
import br.com.dio.OrderManagementAPI.domain.model.Order;
import br.com.dio.OrderManagementAPI.domain.patterns.factory.PaymentStrategyFactory;
import br.com.dio.OrderManagementAPI.domain.patterns.state.CreatedState;
import br.com.dio.OrderManagementAPI.domain.patterns.state.PaidState;
import br.com.dio.OrderManagementAPI.domain.patterns.strategy.PaymentStrategy;
import br.com.dio.OrderManagementAPI.infraestructure.repository.OrderRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderPaymentServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private PaymentStrategyFactory paymentFactory;

    @Mock
    private PaymentStrategy paymentStrategy;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private OrderPaymentService service;

    @Test
    @DisplayName("Deve processar pagamento com sucesso e publicar evento")
    void shouldProcessPaymentSuccessfully() {
        UUID orderId = UUID.randomUUID();
        Order order = Order.builder()
                .id(orderId)
                .total(new BigDecimal("100.00"))
                .state(new CreatedState())
                .build();

        //comportamento do Banco de Dados
        when(repository.findById(orderId)).thenReturn(Optional.of(order));

        //simulando a Factory retornando uma estratégia que exista
        when(paymentFactory.getStrategy("PIX")).thenReturn(paymentStrategy);

        //ACT (Execução)
        service.payOrder(orderId, "PIX");

        //ASSERT (Verificação)
        verify(paymentStrategy).processPayment(new BigDecimal("100.00"));

        assertInstanceOf(PaidState.class, order.getState());

        verify(repository).save(order);

        verify(eventPublisher).publishEvent(any(OrderPaidEvent.class));
    }
}

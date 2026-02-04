package br.com.dio.OrderManagementAPI.domain;

import br.com.dio.OrderManagementAPI.domain.model.Order;
import br.com.dio.OrderManagementAPI.domain.patterns.state.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderStateTest {
    @Test
    @DisplayName("Deve transitar de CRIADO para PAGO com sucesso")
    void shouldPayCreatedOrder() {
        Order order = Order.builder().total(BigDecimal.TEN).build();

        order.pay();

        assertInstanceOf(PaidState.class, order.getState());
    }

    @Test
    @DisplayName("Não deve permitir enviar um pedido que apenas foi CRIADO (sem pagar)")
    void shouldNotShipCreatedOrder() {
        Order order = Order.builder().build();

        assertThrows(IllegalStateException.class, order::ship);
    }

    @Test
    @DisplayName("Deve transitar de PAGO para ENVIADO")
    void shouldShipPaidOrder() {
        Order order = Order.builder().state(new PaidState()).build();

        order.ship();

        assertInstanceOf(ShippedState.class, order.getState());
    }

    @Test
    @DisplayName("Deve transitar de ENVIADO para ENTREGUE")
    void shouldDeliverShippedOrder() {
        Order order = Order.builder().state(new ShippedState()).build();

        order.deliver();

        assertInstanceOf(DeliveredState.class, order.getState());
    }

    @Test
    @DisplayName("Não deve permitir cancelar um pedido que já foi ENVIADO")
    void shouldNotCancelShippedOrder() {
        Order order = Order.builder().state(new ShippedState()).build();

        assertThrows(IllegalStateException.class, order::cancel);
    }

    @Test
    @DisplayName("Deve permitir cancelar um pedido CRIADO")
    void shouldCancelCreatedOrder() {
        Order order = Order.builder().state(new CreatedState()).build();

        order.cancel();

        assertInstanceOf(CanceledState.class, order.getState());
    }
}

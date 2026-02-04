package br.com.dio.OrderManagementAPI.domain.patterns.state;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public class ShippedState extends BaseOrderState {

    @Override
    public void deliver(Order order) {
        System.out.println("ENTREGA: Pedido entregue ao cliente com sucesso.");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        throw new IllegalStateException("Não é possível cancelar um pedido que já está em trânsito.");
    }

    @Override
    public String getDbValue() {
        return "SHIPPED";
    }
}

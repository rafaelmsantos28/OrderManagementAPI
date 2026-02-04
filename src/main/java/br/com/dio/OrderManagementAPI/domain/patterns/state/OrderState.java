package br.com.dio.OrderManagementAPI.domain.patterns.state;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void deliver(Order order);
    void cancel(Order order);

    String getDbValue();
}

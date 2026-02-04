package br.com.dio.OrderManagementAPI.domain.patterns.state;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public abstract class BaseOrderState implements OrderState {
    @Override
    public void pay(Order order){
        throw new IllegalStateException("Esta operação não é permitida no estado atual.");
    }
    @Override
    public void ship(Order order){
        throw new IllegalStateException("Esta operação não é permitida no estado atual.");
    }
    @Override
    public void deliver(Order order){
        throw new IllegalStateException("Esta operação não é permitida no estado atual.");
    }
    @Override
    public void cancel(Order order){
        throw new IllegalStateException("Esta operação não é permitida no estado atual.");
    }
}

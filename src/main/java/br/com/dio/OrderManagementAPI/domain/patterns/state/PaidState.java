package br.com.dio.OrderManagementAPI.domain.patterns.state;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public class PaidState extends BaseOrderState{

    public void ship(Order order){
        System.out.println("Pedido enviado para transportadora");
        order.setState(new ShippedState());
    }

    public void cancel(Order order){
        System.out.println("Estornando pagamento e cancelando...");
        order.setState(new CanceledState());
    }

    @Override
    public String getDbValue() {
        return "PAID";
    }
}

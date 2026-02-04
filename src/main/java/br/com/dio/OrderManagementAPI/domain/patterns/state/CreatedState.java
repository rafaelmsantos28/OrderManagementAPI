package br.com.dio.OrderManagementAPI.domain.patterns.state;

import br.com.dio.OrderManagementAPI.domain.model.Order;

public class CreatedState extends BaseOrderState {

    public void pay(Order order){
        System.out.println("Pagamento processado com sucesso!");
        order.setState(new PaidState());
    }

    public void cancel(Order order){
        order.setState(new CanceledState());
    }

    @Override
    public String getDbValue() {
        return "CREATED";
    }
}

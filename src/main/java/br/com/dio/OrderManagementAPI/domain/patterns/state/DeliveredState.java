package br.com.dio.OrderManagementAPI.domain.patterns.state;

public class DeliveredState extends BaseOrderState{
    @Override
    public String getDbValue() {
        return "DELIVERED";
    }
}

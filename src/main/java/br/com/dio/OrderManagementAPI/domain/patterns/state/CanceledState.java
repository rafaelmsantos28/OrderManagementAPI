package br.com.dio.OrderManagementAPI.domain.patterns.state;

public class CanceledState extends BaseOrderState{

    @Override
    public String getDbValue() {
        return "CANCELED";
    }
}

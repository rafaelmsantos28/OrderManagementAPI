package br.com.dio.OrderManagementAPI.infraestructure.repository;

import br.com.dio.OrderManagementAPI.domain.patterns.state.*;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class OrderStateConverter implements AttributeConverter<OrderState, String> {
    @Override
    public String convertToDatabaseColumn(OrderState state) {
        if(state == null){
            return null;
        }
        return state.getDbValue();
    }

    @Override
    public OrderState convertToEntityAttribute(String dbData) {
        if(dbData == null){
            return new CreatedState();
        }

        return switch (dbData){
            case "CREATED" -> new CreatedState();
            case "PAID" -> new PaidState();
            case "SHIPPED" -> new ShippedState();
            case "DELIVERED" -> new DeliveredState();
            case "CANCELED" -> new CanceledState();
            default -> throw new IllegalArgumentException("Estado desconhecido no banco: " + dbData);
        };
    }
}

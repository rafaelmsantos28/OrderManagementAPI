package br.com.dio.OrderManagementAPI.domain.patterns.template;

import br.com.dio.OrderManagementAPI.domain.model.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("PICKUP")
public class PickupCalculator extends ShippingCalculator{
    @Override
    protected BigDecimal calculateBasicCost(Order order) {
        return BigDecimal.ZERO;
    }
}

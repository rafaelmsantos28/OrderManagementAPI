package br.com.dio.OrderManagementAPI.domain.patterns.template;

import br.com.dio.OrderManagementAPI.domain.model.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("SEDEX")
public class SedexCalculator extends ShippingCalculator {
    @Override
    protected BigDecimal calculateBasicCost(Order order) {
        int itemsCount = order.getItems().stream()
                .mapToInt(item -> item.getQuantity())
                .sum();
        return new BigDecimal(itemsCount * 5 + 20);
    }
}

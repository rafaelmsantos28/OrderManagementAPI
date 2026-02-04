package br.com.dio.OrderManagementAPI.domain.model;


import br.com.dio.OrderManagementAPI.domain.patterns.state.CreatedState;
import br.com.dio.OrderManagementAPI.domain.patterns.state.OrderState;
import br.com.dio.OrderManagementAPI.infraestructure.repository.OrderStateConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name = "tb_orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Convert(converter = OrderStateConverter.class)
    @Builder.Default
    private OrderState state = new CreatedState();

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    private BigDecimal total;


    public void pay(){
        this.state.pay(this);
    }
    public void ship(){
        this.state.ship(this);
    }

    public void deliver() {
        this.state.deliver(this);
    }

    public void cancel(){
        this.state.cancel(this);
    }

    public void calculateTotal() {
        this.total = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
        calculateTotal();
    }
}

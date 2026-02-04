package br.com.dio.OrderManagementAPI.api.controller;

import br.com.dio.OrderManagementAPI.api.dto.CreateOrderRequest;
import br.com.dio.OrderManagementAPI.api.dto.OrderItemDto;
import br.com.dio.OrderManagementAPI.api.dto.OrderResponse;
import br.com.dio.OrderManagementAPI.api.dto.PaymentRequest;
import br.com.dio.OrderManagementAPI.domain.model.Order;
import br.com.dio.OrderManagementAPI.domain.service.OrderPaymentService;
import br.com.dio.OrderManagementAPI.domain.service.OrderService;
import br.com.dio.OrderManagementAPI.infraestructure.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final OrderPaymentService paymentService;
    private final OrderRepository repository;


    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody CreateOrderRequest request, UriComponentsBuilder uriBuilder) {
        Order order = orderService.createOrder(request);

        var uri = uriBuilder.path("/orders/{id}").buildAndExpand(order.getId()).toUri();
        return ResponseEntity.created(uri).body(toResponse(order));
    }


    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> findById(@PathVariable UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/shipping-preview")
    public ResponseEntity<BigDecimal> simulateShipping(@PathVariable UUID id, @RequestParam String type) {
        BigDecimal cost = orderService.calculateShipping(id, type);
        return ResponseEntity.ok(cost);
    }


    @PostMapping("/{id}/pay")
    public ResponseEntity<Void> pay(@PathVariable UUID id, @RequestBody PaymentRequest request) {
        paymentService.payOrder(id, request.paymentMethod());
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{id}/ship")
    public ResponseEntity<Void> ship(@PathVariable UUID id) throws Throwable {
        orderService.shipOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/deliver")
    public ResponseEntity<Void> deliver(@PathVariable UUID id) {
        orderService.deliverOrder(id);
        return ResponseEntity.noContent().build();
    }

    // endpoint para cancelar pedido
    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable UUID id) {
        orderService.cancelOrder(id);
        return ResponseEntity.noContent().build();
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemDto> itemsDto = order.getItems().stream()
                .map(item -> new OrderItemDto(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getPrice()))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getTotal(),
                order.getState().getDbValue(),
                itemsDto
        );
    }
}

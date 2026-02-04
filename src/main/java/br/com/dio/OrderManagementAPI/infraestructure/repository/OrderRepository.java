package br.com.dio.OrderManagementAPI.infraestructure.repository;

import br.com.dio.OrderManagementAPI.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

}

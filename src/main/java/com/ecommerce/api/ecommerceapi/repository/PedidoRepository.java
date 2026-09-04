package com.ecommerce.api.ecommerceapi.repository;

import com.ecommerce.api.ecommerceapi.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

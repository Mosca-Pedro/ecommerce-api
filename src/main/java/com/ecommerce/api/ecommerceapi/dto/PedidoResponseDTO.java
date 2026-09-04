package com.ecommerce.api.ecommerceapi.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long id,
        String nomeCliente,
        String emailCliente,
        BigDecimal total,
        LocalDateTime criadoEm,
        List<ItemPedidoResponseDTO> itens
) {
}
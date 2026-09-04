package com.ecommerce.api.ecommerceapi.dto;

public record ItemPedidoRequestDTO(
        Long produtoId,
        Integer quantidade
) {
}
package com.ecommerce.api.ecommerceapi.dto;

import java.math.BigDecimal;

public record ProdutoDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        String imagemUrl,
        boolean disponivel
) {
}
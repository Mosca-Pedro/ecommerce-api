package com.ecommerce.api.ecommerceapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record PedidoRequestDTO(
        @NotBlank String nomeCliente,
        @NotBlank @Email String emailCliente,
        @NotEmpty @Valid List<ItemPedidoRequestDTO> itens
) {
}

package com.ecommerce.api.ecommerceapi.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho
) {
    public static ErrorResponse of(int status, String erro, String mensagem, String caminho) {
        return new ErrorResponse(LocalDateTime.now(), status, erro, mensagem, caminho);
    }
}
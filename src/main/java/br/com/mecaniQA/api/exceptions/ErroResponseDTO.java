package br.com.mecaniQA.api.exceptions;

import java.time.Instant;

public record ErroResponseDTO(
        Instant timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho
) {
}

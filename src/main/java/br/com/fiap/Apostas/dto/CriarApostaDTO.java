package br.com.fiap.Apostas.dto;

import br.com.fiap.Apostas.enums.ResultadoAposta;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record CriarApostaDTO(
        @NotNull Long apostadorId,
        @NotNull Double valor,
        @NotNull ResultadoAposta resultado,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime dataHora
) {}

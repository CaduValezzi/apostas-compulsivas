package br.com.fiap.Apostas.dto;


import jakarta.validation.constraints.NotNull;

public record CriarApostaDTO(
        Long apostadorId,
        ApostadorRef apostador,
        @NotNull Double valor,
        @NotNull String resultado
) {
        public static record ApostadorRef(Long id) {}
}
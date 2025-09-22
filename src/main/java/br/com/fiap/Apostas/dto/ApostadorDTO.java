package br.com.fiap.Apostas.dto;

import br.com.fiap.Apostas.enums.NivelRisco;
import br.com.fiap.Apostas.model.Apostador;

public record ApostadorDTO(
        Long id,
        String nome,
        String email,
        NivelRisco nivelRisco
) {
    public static ApostadorDTO fromEntity(Apostador apostador) {
        return new ApostadorDTO(
                apostador.getId(),
                apostador.getNome(),
                apostador.getEmail(),
                apostador.getNivelRisco()
        );
    }
}
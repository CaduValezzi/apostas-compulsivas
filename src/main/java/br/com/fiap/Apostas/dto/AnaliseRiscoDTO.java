package br.com.fiap.Apostas.dto;

import br.com.fiap.Apostas.enums.NivelRisco;

public record AnaliseRiscoDTO(
        NivelRisco nivelRisco,
        String mensagem,
        int apostasUltimas24h
) {}
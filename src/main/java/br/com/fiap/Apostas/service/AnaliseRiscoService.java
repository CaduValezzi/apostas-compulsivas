package br.com.fiap.Apostas.service;

import br.com.fiap.Apostas.dto.AnaliseRiscoDTO;
import br.com.fiap.Apostas.enums.NivelRisco;
import br.com.fiap.Apostas.exception.ResourceNotFoundException;
import br.com.fiap.Apostas.model.Aposta;
import br.com.fiap.Apostas.model.Apostador;
import br.com.fiap.Apostas.repository.ApostaRepository;
import br.com.fiap.Apostas.repository.ApostadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnaliseRiscoService {

    @Autowired
    private ApostaRepository apostaRepository;

    @Autowired
    private ApostadorRepository apostadorRepository;

    public AnaliseRiscoDTO analisar(Long apostadorId) {
        Apostador apostador = apostadorRepository.findById(apostadorId)
                .orElseThrow(() -> new ResourceNotFoundException("Apostador não encontrado com o id: " + apostadorId));

        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime ha24Horas = agora.minusHours(24);

        List<Aposta> apostasRecentes = apostaRepository.findByApostadorIdAndDataHoraBetween(apostadorId, ha24Horas, agora);
        int quantidadeApostas24h = apostasRecentes.size();

        NivelRisco novoNivelRisco;
        String mensagem;

        if (quantidadeApostas24h > 15) {
            novoNivelRisco = NivelRisco.RISCO_ALTO;
            mensagem = "Risco ALTO detectado: Frequência de apostas muito elevada nas últimas 24 horas.";
        } else if (quantidadeApostas24h > 7) {
            novoNivelRisco = NivelRisco.RISCO_MODERADO;
            mensagem = "Risco MODERADO detectado: Frequência de apostas acima do normal.";
        } else {
            novoNivelRisco = NivelRisco.SEM_RISCO;
            mensagem = "Nenhum risco aparente detectado com base na frequência de apostas.";
        }


        if (apostador.getNivelRisco() != novoNivelRisco) {
            apostador.setNivelRisco(novoNivelRisco);
            apostadorRepository.save(apostador);
        }

        return new AnaliseRiscoDTO(novoNivelRisco, mensagem, quantidadeApostas24h);
    }
}
package br.com.fiap.Apostas.service;

import br.com.fiap.Apostas.dto.CriarApostaDTO;
import br.com.fiap.Apostas.exception.ResourceNotFoundException;
import br.com.fiap.Apostas.model.Aposta;
import br.com.fiap.Apostas.model.Apostador;
import br.com.fiap.Apostas.repository.ApostaRepository;
import br.com.fiap.Apostas.repository.ApostadorRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ApostaService {

    private final ApostaRepository apostaRepository;
    private final ApostadorRepository apostadorRepository;

    public ApostaService(ApostaRepository apostaRepository, ApostadorRepository apostadorRepository) {
        this.apostaRepository = apostaRepository;
        this.apostadorRepository = apostadorRepository;
    }

    public Aposta criar(CriarApostaDTO dto) {
        Long apostadorId = dto.apostadorId();
        if (apostadorId == null) {
            throw new IllegalArgumentException("apostadorId não informado");
        }
        Apostador apostador = apostadorRepository.findById(apostadorId)
                .orElseThrow(() -> new ResourceNotFoundException("Apostador não encontrado com id: " + apostadorId));

        Aposta aposta = new Aposta();
        aposta.setApostador(apostador);
        aposta.setValor(BigDecimal.valueOf(dto.valor()));
        aposta.setResultado(dto.resultado());
        aposta.setDataHora(dto.dataHora());


        return apostaRepository.save(aposta);
    }

    public List<Aposta> listar() {
        return apostaRepository.findAll();
    }
}

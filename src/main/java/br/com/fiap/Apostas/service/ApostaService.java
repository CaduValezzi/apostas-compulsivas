package br.com.fiap.Apostas.service;

import br.com.fiap.Apostas.dto.CriarApostaDTO;
import br.com.fiap.Apostas.exception.ResourceNotFoundException;
import br.com.fiap.Apostas.model.Aposta;
import br.com.fiap.Apostas.model.Apostador;
import br.com.fiap.Apostas.repository.ApostaRepository;
import br.com.fiap.Apostas.repository.ApostadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApostaService {
    @Autowired
    private ApostaRepository apostaRepository;

    @Autowired
    private ApostadorRepository apostadorRepository;

    public Aposta criar(CriarApostaDTO criarApostaDTO) {
        Apostador apostador = apostadorRepository.findById(criarApostaDTO.apostadorId())
                .orElseThrow(() -> new ResourceNotFoundException("Apostador não encontrado com o id: " + criarApostaDTO.apostadorId()));

        Aposta aposta = new Aposta();
        aposta.setApostador(apostador);
        aposta.setValor(criarApostaDTO.valor());
        aposta.setResultado(criarApostaDTO.resultado());

        return apostaRepository.save(aposta);
    }
}
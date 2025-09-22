package br.com.fiap.Apostas.service;

import br.com.fiap.Apostas.dto.ApostadorDTO;
import br.com.fiap.Apostas.dto.CriarApostadorDTO;
import br.com.fiap.Apostas.exception.ResourceNotFoundException;
import br.com.fiap.Apostas.model.Apostador;
import br.com.fiap.Apostas.repository.ApostadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApostadorService {

    @Autowired
    private ApostadorRepository apostadorRepository;

    public ApostadorDTO criar(CriarApostadorDTO criarApostadorDTO) {
        Apostador apostador = new Apostador();
        apostador.setNome(criarApostadorDTO.nome());
        apostador.setEmail(criarApostadorDTO.email());
        apostador.setCpf(criarApostadorDTO.cpf());
        apostador.setDataNascimento(criarApostadorDTO.dataNascimento());
        Apostador savedApostador = apostadorRepository.save(apostador);
        return ApostadorDTO.fromEntity(savedApostador);
    }

    public ApostadorDTO buscarPorId(Long id) {
        Apostador apostador = apostadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Apostador não encontrado com o id: " + id));
        return ApostadorDTO.fromEntity(apostador);
    }

    public List<ApostadorDTO> listarTodos() {
        return apostadorRepository.findAll().stream()
                .map(ApostadorDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
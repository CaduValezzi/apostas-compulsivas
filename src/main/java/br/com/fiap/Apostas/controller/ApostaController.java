package br.com.fiap.Apostas.controller;

import br.com.fiap.Apostas.dto.CriarApostaDTO;
import br.com.fiap.Apostas.model.Aposta;
import br.com.fiap.Apostas.service.ApostaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apostas")
public class ApostaController {

    private final ApostaService apostaService;

    public ApostaController(ApostaService apostaService) {
        this.apostaService = apostaService;
    }

    @PostMapping
    public ResponseEntity<Aposta> criar(@Valid @RequestBody CriarApostaDTO dto) {
        Aposta criada = apostaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @GetMapping
    public List<Aposta> listar() {
        return apostaService.listar();
    }
}

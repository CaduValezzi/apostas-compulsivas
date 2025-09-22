package br.com.fiap.Apostas.controller;

import br.com.fiap.Apostas.model.Aposta;
import br.com.fiap.Apostas.repository.ApostaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apostas")
public class ApostaController {

    private final ApostaRepository repository;

    public ApostaController(ApostaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Aposta criar(@RequestBody Aposta aposta) {
        return repository.save(aposta);
    }

    @GetMapping
    public List<Aposta> listar() {
        return repository.findAll();
    }
}

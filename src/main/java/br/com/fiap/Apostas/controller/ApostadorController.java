package br.com.fiap.Apostas.controller;

import br.com.fiap.Apostas.dto.AnaliseRiscoDTO;
import br.com.fiap.Apostas.dto.ApostadorDTO;
import br.com.fiap.Apostas.dto.CriarApostadorDTO;
import br.com.fiap.Apostas.service.AnaliseRiscoService;
import br.com.fiap.Apostas.service.ApostadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apostadores")
public class ApostadorController {

    @Autowired
    private ApostadorService apostadorService;

    @Autowired
    private AnaliseRiscoService analiseRiscoService;

    @GetMapping
    public ResponseEntity<List<ApostadorDTO>> listarTodos() {
        return ResponseEntity.ok(apostadorService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApostadorDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(apostadorService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ApostadorDTO> criar(@Valid @RequestBody CriarApostadorDTO criarApostadorDTO) {
        ApostadorDTO apostadorSalvo = apostadorService.criar(criarApostadorDTO);
        return new ResponseEntity<>(apostadorSalvo, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/analisar-risco")
    public ResponseEntity<AnaliseRiscoDTO> analisarRisco(@PathVariable Long id) {
        AnaliseRiscoDTO resultadoAnalise = analiseRiscoService.analisar(id);
        return ResponseEntity.ok(resultadoAnalise);
    }
}
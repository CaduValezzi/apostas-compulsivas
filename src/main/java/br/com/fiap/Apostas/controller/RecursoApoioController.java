package br.com.fiap.Apostas.controller;

import br.com.fiap.Apostas.model.RecursoApoio;
import br.com.fiap.Apostas.service.RecursoApoioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recursos")
public class RecursoApoioController {

    private final RecursoApoioService service;

    public RecursoApoioController(RecursoApoioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RecursoApoio>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}

package br.com.fiap.Apostas.service;

import br.com.fiap.Apostas.model.RecursoApoio;
import br.com.fiap.Apostas.repository.RecursoApoioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecursoApoioService {

    private final RecursoApoioRepository repository;

    public RecursoApoioService(RecursoApoioRepository repository) {
        this.repository = repository;
    }

    public List<RecursoApoio> listar() {
        return repository.findAll();
    }
}

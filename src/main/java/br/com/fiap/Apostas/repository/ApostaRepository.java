package br.com.fiap.Apostas.repository;

import br.com.fiap.Apostas.model.Aposta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ApostaRepository extends JpaRepository<Aposta, Long> {
    // Busca apostas de um apostador específico em um determinado período de tempo
    List<Aposta> findByApostadorIdAndDataHoraBetween(Long apostadorId, LocalDateTime start, LocalDateTime end);
}
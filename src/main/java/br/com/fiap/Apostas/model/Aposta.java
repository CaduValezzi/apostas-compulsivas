package br.com.fiap.Apostas.model;

import br.com.fiap.Apostas.enums.ResultadoAposta;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Aposta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private LocalDateTime dataHora = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResultadoAposta resultado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apostador_id", nullable = false)
    @JsonIgnore
    private Apostador apostador;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public ResultadoAposta getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoAposta resultado) {
        this.resultado = resultado;
    }

    public Apostador getApostador() {
        return apostador;
    }

    public void setApostador(Apostador apostador) {
        this.apostador = apostador;
    }

    public void setValor(Double valor) {
    }

    public void setResultado(String resultado) {
    }
}

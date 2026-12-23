package br.com.securefinances.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

//@Entity
//@Table (name = "receita")
public class Receita {

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    private TipoReceita tipoValorRecebido;

    @NotNull
    @DecimalMin(value = "0.01")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal valor;

    @NotNull
    @Column (nullable = false)
    private LocalDate dataRecebimento;

    protected Receita(){}

    public Receita(Usuario usuario, TipoReceita tipoValorRecebido, BigDecimal valor, LocalDate dataRecebimento) {
        this.usuario = usuario;
        this.tipoValorRecebido = tipoValorRecebido;
        this.valor = valor;
        this.dataRecebimento = dataRecebimento;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoReceita getTipoValorRecebido() {
        return tipoValorRecebido;
    }

    public void setTipoValorRecebido(TipoReceita tipoValorRecebido) {
        this.tipoValorRecebido = tipoValorRecebido;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getDataRecebimento() {
        return dataRecebimento;
    }

    public void setDataRecebimento(LocalDate dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
    }
}

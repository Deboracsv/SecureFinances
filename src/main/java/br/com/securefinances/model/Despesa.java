package br.com.securefinances.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

//@Entity
//@Table (name = "despesas")
public class Despesa {
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    @NotNull
    private CategoriaDespesas categoriaDespesas;


    @NotNull
    @DecimalMin(value = "0.01")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal valorGasto;

    @NotNull
    @Column(nullable = false)
    private LocalDate dataDespesa;

    @Column(length = 255)
    private String descricao;

    public Despesa(Usuario usuario, CategoriaDespesas categoriaDespesas, BigDecimal valorGasto, LocalDate dataDespesa, String descricao) {
        this.usuario = usuario;
        this.categoriaDespesas = categoriaDespesas;
        this.valorGasto = valorGasto;
        this.dataDespesa = dataDespesa;
        this.descricao = descricao;
    }

    protected Despesa(){}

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

    public CategoriaDespesas getCategoriaDespesas() {
        return categoriaDespesas;
    }

    public void setCategoriaDespesas(CategoriaDespesas categoriaDespesas) {
        this.categoriaDespesas = categoriaDespesas;
    }

    public BigDecimal getValorGasto() {
        return valorGasto;
    }

    public void setValorGasto(BigDecimal valorGasto) {
        this.valorGasto = valorGasto;
    }

    public LocalDate getDataDespesa() {
        return dataDespesa;
    }

    public void setDataDespesa(LocalDate dataDespesa) {
        this.dataDespesa = dataDespesa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

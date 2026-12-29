package br.com.securefinances.dto;

import br.com.securefinances.model.CategoriaDespesas;
import br.com.securefinances.model.Usuario;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DespesaRespostaDto {
    private Long id;
    private CategoriaDespesas categoriaDespesas;
    private BigDecimal valorGasto;
    private LocalDate dataDespesa;
    private String descricao;

    public DespesaRespostaDto() {
    }

    public DespesaRespostaDto(Long id, CategoriaDespesas categoriaDespesas, BigDecimal valorGasto, LocalDate dataDespesa, String descricao) {
        this.id = id;
        this.categoriaDespesas = categoriaDespesas;
        this.valorGasto = valorGasto;
        this.dataDespesa = dataDespesa;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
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

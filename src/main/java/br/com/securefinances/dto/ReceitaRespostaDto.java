package br.com.securefinances.dto;

import br.com.securefinances.model.TipoReceita;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReceitaRespostaDto {
    private Long id;
    private TipoReceita tipoReceita;
    private BigDecimal valor;
    private LocalDate dataRecebimento;
    private String descricao;

    public ReceitaRespostaDto() {
    }

    public ReceitaRespostaDto(Long id, TipoReceita tipoReceita, BigDecimal valor, LocalDate dataRecebimento, String descricao) {
        this.id = id;
        this.tipoReceita = tipoReceita;
        this.valor = valor;
        this.dataRecebimento = dataRecebimento;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoReceita getTipoReceita() {
        return tipoReceita;
    }

    public void setTipoReceita(TipoReceita tipoReceita) {
        this.tipoReceita = tipoReceita;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

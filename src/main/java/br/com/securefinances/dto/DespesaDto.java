package br.com.securefinances.dto;

import br.com.securefinances.model.CategoriaDespesas;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DespesaDto {

    @NotNull(message = "Opção é obrigatória")
    private CategoriaDespesas categoriaDespesas;

    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero")
    private BigDecimal valorGasto;

    @NotNull(message = "Data é obrigatória.")
    private LocalDate dataDespesa;

    @NotBlank(message = "A descrição é obrigatória")
    @Size(max = 150, message = "A descrição deve ter no máximo 150 caracteres")
    private String descricao;

    public DespesaDto(CategoriaDespesas categoriaDespesas, BigDecimal valorGasto, LocalDate dataDespesa, String descricao) {
        this.categoriaDespesas = categoriaDespesas;
        this.valorGasto = valorGasto;
        this.dataDespesa = dataDespesa;
        this.descricao = descricao;
    }

    public DespesaDto() {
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

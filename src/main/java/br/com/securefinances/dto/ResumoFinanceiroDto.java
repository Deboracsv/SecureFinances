package br.com.securefinances.dto;

import java.math.BigDecimal;

public class ResumoFinanceiroDto {
    private BigDecimal totalReceitas;
    private BigDecimal totalDespesas;
    private BigDecimal saldoDisponivel;

    public ResumoFinanceiroDto(BigDecimal totalReceitas, BigDecimal totalDespesas, BigDecimal saldoDisponivel) {
        this.totalReceitas = totalReceitas;
        this.totalDespesas = totalDespesas;
        this.saldoDisponivel = saldoDisponivel;
    }

    public BigDecimal getTotalReceitas() {
        return totalReceitas;
    }

    public BigDecimal getTotalDespesas() {
        return totalDespesas;
    }

    public BigDecimal getSaldoDisponivel() {
        return saldoDisponivel;
    }
}

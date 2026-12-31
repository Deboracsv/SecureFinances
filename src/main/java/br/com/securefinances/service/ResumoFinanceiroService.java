package br.com.securefinances.service;

import br.com.securefinances.dto.ResumoDespesasMensalDto;
import br.com.securefinances.dto.ResumoFinanceiroDto;
import br.com.securefinances.model.CategoriaDespesas;
import br.com.securefinances.model.Despesa;
import br.com.securefinances.model.Receita;
import br.com.securefinances.repository.DespesasRepository;
import br.com.securefinances.repository.ReceitaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.PublicKey;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResumoFinanceiroService {
    private final DespesasRepository despesasRepository;
    private final ReceitaRepository receitaRepository;

    public ResumoFinanceiroService(DespesasRepository despesasRepository, ReceitaRepository receitaRepository) {
        this.despesasRepository = despesasRepository;
        this.receitaRepository = receitaRepository;
    }

    public BigDecimal totalReceita(Long usuarioId){
        List<Receita> receitas = receitaRepository.findAllByUsuarioId(usuarioId);

        List<BigDecimal> valoresReceitas = receitas.stream().map(receita -> receita.getValor()).toList();

        BigDecimal total = valoresReceitas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        return total;

    }

    public BigDecimal totalDespesas(Long usuarioId){
        List<Despesa> despesas = despesasRepository.findAllByUsuarioId(usuarioId);

        List<BigDecimal> valoresDespesas = despesas.stream().map(despesa -> despesa.getValorGasto()).toList();

        BigDecimal total = valoresDespesas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        return total;
    }

    public BigDecimal calcularSaldoDisponivel(Long usuarioId){
        BigDecimal receita = totalReceita(usuarioId);
        BigDecimal despesa = totalDespesas(usuarioId);

        BigDecimal saldo = receita.subtract(despesa);

        return saldo;
    }

    public ResumoFinanceiroDto gerarResumoFinanceiro(Long usuarioId){
        BigDecimal receita = totalReceita(usuarioId);
        BigDecimal despesa = totalDespesas(usuarioId);

        BigDecimal saldoDisponivel = receita.subtract(despesa);

        ResumoFinanceiroDto dto = new ResumoFinanceiroDto(receita, despesa, saldoDisponivel);

        return dto;

    }

    //HISTORICO MENSAL

    public ResumoFinanceiroDto historicoMensal(Long usuarioId, int ano, int mes){
        LocalDate mesHistorico = LocalDate.of(ano, mes, 1);
        int diasMes = mesHistorico.lengthOfMonth();

        LocalDate dataFinal = mesHistorico.withDayOfMonth(diasMes);

        List<Receita> receitas = receitaRepository.findByUsuarioIdAndDataRecebimentoBetween(usuarioId, mesHistorico, dataFinal);

        List<Despesa> despesas = despesasRepository.findByUsuarioIdAndDataDespesaBetween(usuarioId, mesHistorico, dataFinal);

        List<BigDecimal> valoresReceitas = receitas.stream().map(receita -> receita.getValor()).toList();

        List<BigDecimal> valoresDespesas = despesas.stream().map(despesa -> despesa.getValorGasto()).toList();

        BigDecimal totalDespesas = valoresDespesas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalReceitas = valoresReceitas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal saldoDisponivel = totalReceitas.subtract(totalDespesas);

        ResumoFinanceiroDto resumoFinanceiro = new ResumoFinanceiroDto(totalReceitas, totalDespesas, saldoDisponivel);

        return resumoFinanceiro;
    }
    public ResumoDespesasMensalDto historicoMensalDespesa(Long usuarioId, int ano, int mes){
        LocalDate mesHistorico = LocalDate.of(ano, mes, 1);
        int diasMes = mesHistorico.lengthOfMonth();

        LocalDate dataFinal = mesHistorico.withDayOfMonth(diasMes);

        List<Despesa> despesas = despesasRepository.findByUsuarioIdAndDataDespesaBetween(usuarioId, mesHistorico, dataFinal);

        Map<CategoriaDespesas, BigDecimal> despesasMes = despesas.stream().collect(Collectors.groupingBy(Despesa::getCategoriaDespesas,
                Collectors.reducing(BigDecimal.ZERO,  Despesa::getValorGasto, BigDecimal::add)));

        ResumoDespesasMensalDto resumoDespesasMensalDto = new ResumoDespesasMensalDto(despesasMes);

        return resumoDespesasMensalDto;

    }
}

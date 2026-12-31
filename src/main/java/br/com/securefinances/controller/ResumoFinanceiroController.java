package br.com.securefinances.controller;

import br.com.securefinances.dto.ResumoDespesasMensalDto;
import br.com.securefinances.dto.ResumoFinanceiroDto;
import br.com.securefinances.service.ResumoFinanceiroService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/resumo-financeiro")
@Validated
public class ResumoFinanceiroController {
    private final ResumoFinanceiroService resumoFinanceiroService;

    public ResumoFinanceiroController(ResumoFinanceiroService resumoFinanceiroService) {
        this.resumoFinanceiroService = resumoFinanceiroService;
    }

    @GetMapping
    public ResumoFinanceiroDto resumoFinanceiro(@AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        ResumoFinanceiroDto dto = resumoFinanceiroService.gerarResumoFinanceiro(idUsuario);

        return dto;
    }

    @GetMapping("/mensal")
    public ResumoFinanceiroDto resumofinanceiroMensal(@RequestParam @Min (1) @Max(12) int mes, @RequestParam @Min (2010)
    @Max(2100) int ano, @AuthenticationPrincipal Jwt jwt){
         Long idUsuario = Long.valueOf(jwt.getSubject());

         ResumoFinanceiroDto resposta = resumoFinanceiroService.historicoMensal(idUsuario, ano, mes);

         return resposta;
    }

    @GetMapping("/despesa-mensal")
    public ResumoDespesasMensalDto mensalDespesa(@RequestParam @Min (1) @Max(12) int mes, @RequestParam @Min (2010)
    @Max(2100) int ano, @AuthenticationPrincipal Jwt jwt) {
        Long idUsuario = Long.valueOf(jwt.getSubject());

        ResumoDespesasMensalDto resposta = resumoFinanceiroService.historicoMensalDespesa(idUsuario, ano, mes);

        return resposta;
    }


}

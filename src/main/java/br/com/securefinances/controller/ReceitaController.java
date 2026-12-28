package br.com.securefinances.controller;

import br.com.securefinances.dto.ReceitaRespostaDto;
import br.com.securefinances.service.ReceitaService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {
    private final ReceitaService receitaService;

    public ReceitaController(ReceitaService receitaService) {
        this.receitaService = receitaService;
    }

    @GetMapping
    public List <ReceitaRespostaDto>  listarReceitasUsuario(@AuthenticationPrincipal Jwt jwt){
        Long id = Long.valueOf(jwt.getSubject()); // converter para Long
        List<ReceitaRespostaDto> resposta = receitaService.listarReceitasPorUsuario(id);

        return resposta;
    }
}

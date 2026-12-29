package br.com.securefinances.controller;

import br.com.securefinances.dto.ReceitaDto;
import br.com.securefinances.dto.ReceitaRespostaDto;
import br.com.securefinances.service.ReceitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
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

    @PostMapping
    public ReceitaRespostaDto cadastrarReceitas(@Valid @RequestBody  ReceitaDto dto, @AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());
        ReceitaRespostaDto respostaDto = receitaService.cadastrarReceita(dto, idUsuario);

        return respostaDto;
    }

    @GetMapping("/{id}")
    public ReceitaRespostaDto buscarIdReceita(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt ){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        ReceitaRespostaDto respostaDto = receitaService.buscarReceitaPorId(id, idUsuario);

        return respostaDto;
    }

    @PutMapping("/{id}")
    public ReceitaRespostaDto atualizarReceita(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ReceitaDto dto){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        ReceitaRespostaDto respostaDto = receitaService.atualizarReceita(id, idUsuario, dto);

        return respostaDto;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluirReceita(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        boolean excluido = receitaService.excluirReceita(id, idUsuario);

        return ResponseEntity.status(HttpStatus.OK).body("Receita excluída com sucesso");
    }
}

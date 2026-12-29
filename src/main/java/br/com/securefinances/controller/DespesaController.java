package br.com.securefinances.controller;

import br.com.securefinances.dto.DespesaDto;
import br.com.securefinances.dto.DespesaRespostaDto;
import br.com.securefinances.service.DespesaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesaController {
    private final DespesaService despesaService;

    public DespesaController(DespesaService despesaService) {
        this.despesaService = despesaService;
    }

    @PostMapping
    public DespesaRespostaDto cadastrarDespesa(@Valid  @RequestBody DespesaDto dto, @AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        DespesaRespostaDto respostaDto = despesaService.cadastrarDespesa(dto, idUsuario);

        return respostaDto;

    }

    @GetMapping
    public List<DespesaRespostaDto> listarDespesas(@AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        List <DespesaRespostaDto> lista = despesaService.listarDespesasPorUsuario(idUsuario);
        return lista;
    }

    @GetMapping("/{id}")
    public DespesaRespostaDto buscarDespesaId(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        DespesaRespostaDto respostaDto = despesaService.buscarDespesaPeloId(id, idUsuario);

        return respostaDto;

    }

    @PutMapping("/{id}")
    public DespesaRespostaDto atualizarDespesa(@PathVariable Long id, @Valid @RequestBody DespesaDto dto, @AuthenticationPrincipal Jwt jwt ){
        Long idUsuario = Long.valueOf(jwt.getSubject());
        DespesaRespostaDto respostaDto = despesaService.atualizarDespesa(id, idUsuario, dto);

        return respostaDto;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluirDespesa(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt){
        Long idUsuario = Long.valueOf(jwt.getSubject());

        despesaService.excluirDespesa(id, idUsuario);

        return ResponseEntity.status(HttpStatus.OK).body("Despesa deletada com sucesso.");

    }

}

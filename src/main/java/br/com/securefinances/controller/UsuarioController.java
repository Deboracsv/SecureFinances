package br.com.securefinances.controller;

import br.com.securefinances.dto.UsuarioDto;
import br.com.securefinances.dto.UsuarioRespostaDto;
import br.com.securefinances.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioRespostaDto> cadastrarUsuario(@Valid @RequestBody UsuarioDto dto) {

        UsuarioRespostaDto respostaDto = usuarioService.cadastrarUsuario(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(respostaDto);
    }
}


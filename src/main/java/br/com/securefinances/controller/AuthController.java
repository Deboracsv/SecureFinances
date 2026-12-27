package br.com.securefinances.controller;

import br.com.securefinances.dto.LoginDto;
import br.com.securefinances.dto.RefreshTokenDto;
import br.com.securefinances.dto.TokenRespostaDto;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private  final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenRespostaDto> login(@Valid @RequestBody LoginDto loginDto) {
        Usuario usuario = authService.autenticar(loginDto);
        String tokenLogin = authService.gerarTokenLogin(usuario);
        String refreshToken = authService.gerarRefreshToken(usuario);

        TokenRespostaDto respostaDto = new TokenRespostaDto(tokenLogin, refreshToken);
        return ResponseEntity.ok(respostaDto);

    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenRespostaDto> renovacaoToken(
            @RequestBody RefreshTokenDto refreshTokenDto) {
        TokenRespostaDto respostaDto = authService.renovarAccessToken(refreshTokenDto.getRefreshToken());

        return ResponseEntity.ok(respostaDto);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody RefreshTokenDto dto) {
        authService.logout(dto.getRefreshToken());
        return ResponseEntity.noContent().build();
    }
}

package br.com.securefinances.service;

import br.com.securefinances.dto.LoginDto;
import br.com.securefinances.dto.TokenRespostaDto;
import br.com.securefinances.exception.CredenciaisInvalidasException;
import br.com.securefinances.model.RefreshToken;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.repository.RefreshTokenRepository;
import br.com.securefinances.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final RefreshTokenRepository refreshTokenRepository;
    private final SecureRandom secureRandom;



    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder, RefreshTokenRepository refreshTokenRepository, SecureRandom secureRandom) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.refreshTokenRepository = refreshTokenRepository;
        this.secureRandom = secureRandom;
    }

    public Usuario autenticar(LoginDto loginDto){
        Usuario usuario = usuarioRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new CredenciaisInvalidasException("E-mail ou senha inválidos"));
        boolean senha = passwordEncoder.matches(loginDto.getSenha(), usuario.getSenhaHash());


        if (!senha){
            throw new CredenciaisInvalidasException("E-mail ou senha inválidos");
        }

        return usuario;
    }


    public String gerarTokenLogin(Usuario usuario){
        JwsHeader cabecalho = JwsHeader.with(MacAlgorithm.HS256).build();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(usuario.getId().toString()).issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(900))
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(cabecalho, claims)
        ).getTokenValue();
    }

    private String gerarTokenAleatorio() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private String gerarHash(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException erro) {
            throw new IllegalStateException("Erro ao gerar hash do token", erro);
        }
    }

    public String gerarRefreshToken(Usuario usuario) {
        String token = gerarTokenAleatorio();

        String hash = gerarHash(token);

        Instant expiracao = Instant.now().plusSeconds(15L * 24 * 60 * 60);

        RefreshToken refreshToken = new RefreshToken(hash, usuario, expiracao);

        refreshTokenRepository.save(refreshToken);

        return token;
    }

    @Transactional
    public TokenRespostaDto renovarAccessToken(String token) {
        String hash = gerarHash(token);

        RefreshToken refreshToken = refreshTokenRepository.findByTokenHash(hash)
                .orElseThrow(() -> new CredenciaisInvalidasException("Refresh token inválido"));

        if (refreshToken.getDataExpiracao().isBefore(Instant.now())) {
            throw new CredenciaisInvalidasException("Refresh token expirado");
        }

        if (refreshToken.isRevogadoToken()) {
            throw new CredenciaisInvalidasException("Refresh token revogado");
        }

        refreshToken.setRevogadoToken(true);

        String gerarAcesso = gerarTokenLogin(refreshToken.getUsuario());
        String novoRefreshToken = gerarRefreshToken(refreshToken.getUsuario());

        TokenRespostaDto respostaDto = new TokenRespostaDto(gerarAcesso, novoRefreshToken);


        return respostaDto;

    }

    @Transactional
    public void logout(String token) {
        String hash = gerarHash(token);

        RefreshToken refreshToken = refreshTokenRepository.findByTokenHash(hash)
                .orElseThrow(() ->
                        new CredenciaisInvalidasException("Refresh token inválido"));

        refreshToken.setRevogadoToken(true);
    }

}

package br.com.securefinances.service;

import br.com.securefinances.dto.LoginDto;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;


    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
    }

    public Usuario autenticar(LoginDto loginDto){
        Usuario usuario = usuarioRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos"));
        boolean senha = passwordEncoder.matches(loginDto.getSenha(), usuario.getSenhaHash());

        if (!senha){
            throw new RuntimeException("E-mail ou senha inválidos");
        }

        return usuario;
    }


    public String gerarTokenLogin(Usuario usuario){
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(usuario.getId().toString()).issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(900))
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims))
                .getTokenValue();
    }

}

package br.com.securefinances.service;

import br.com.securefinances.dto.UsuarioDto;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.repository.UsuarioRepository;
import br.com.securefinances.dto.UsuarioRespostaDto;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioRespostaDto cadastrarUsuario(UsuarioDto dto){
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }
        String senhaCriptografada = passwordEncoder.encode(dto.getSenha());

        Usuario usuario = new Usuario(dto.getNome(), dto.getEmail(), senhaCriptografada);

        Usuario salvo = usuarioRepository.save(usuario);

        UsuarioRespostaDto respostaDto = new UsuarioRespostaDto(salvo.getId(), salvo.getNome(), salvo.getEmail());

        return respostaDto;
    }


}

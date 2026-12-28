package br.com.securefinances.service;

import br.com.securefinances.dto.ReceitaDto;
import br.com.securefinances.dto.ReceitaRespostaDto;
import br.com.securefinances.exception.DatasInvalidasReceitaException;
import br.com.securefinances.model.Receita;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.repository.ReceitaRepository;
import br.com.securefinances.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReceitaService {
    private final ReceitaRepository receitaRepository;
    private final UsuarioRepository usuarioRepository;

    public ReceitaService(ReceitaRepository receitaRepository, UsuarioRepository usuarioRepository) {
        this.receitaRepository = receitaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public ReceitaRespostaDto cadastrarReceita(ReceitaDto dto, Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new DatasInvalidasReceitaException("Usuario não encontrado."));

        LocalDate dataAtual = LocalDate.now();

        if (dto.getDataRecebimento().isAfter(dataAtual)){
            throw new DatasInvalidasReceitaException("Data futura é inválida");
        }

        Receita receita = new Receita(usuario, dto.getTipoReceita(), dto.getValor(), dto.getDataRecebimento(), dto.getDescricao());

        Receita receitaSalva = receitaRepository.save(receita);

        ReceitaRespostaDto respostaDto = new ReceitaRespostaDto(receitaSalva.getId(), receitaSalva.getTipoReceita(), receitaSalva.getValor(),
                receitaSalva.getDataRecebimento(), receitaSalva.getDescricao());

        return respostaDto;

    }

    public List<ReceitaRespostaDto> listarReceitasPorUsuario( Long usuarioId){

        List<Receita> receitasUsuario = receitaRepository.findAllByUsuarioId(usuarioId);

        List<ReceitaRespostaDto> dtos = receitasUsuario.stream().map(receita -> new ReceitaRespostaDto(receita.getId(),
                receita.getTipoReceita(), receita.getValor(), receita.getDataRecebimento(), receita.getDescricao())).toList();

        return dtos;
    }
}

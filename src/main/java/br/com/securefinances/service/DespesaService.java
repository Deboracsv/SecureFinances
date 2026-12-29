package br.com.securefinances.service;

import br.com.securefinances.dto.DespesaDto;
import br.com.securefinances.dto.DespesaRespostaDto;
import br.com.securefinances.exception.DatasAndUserInvalidosException;
import br.com.securefinances.exception.DespesaNaoEncontradaException;
import br.com.securefinances.model.Despesa;
import br.com.securefinances.model.Usuario;
import br.com.securefinances.repository.DespesasRepository;
import br.com.securefinances.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DespesaService {
    private final DespesasRepository despesasRepository;
    private final UsuarioRepository usuarioRepository;


    public DespesaService(DespesasRepository despesasRepository, UsuarioRepository usuarioRepository) {
        this.despesasRepository = despesasRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public DespesaRespostaDto cadastrarDespesa(DespesaDto dto, Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(()
                -> new DespesaNaoEncontradaException("Usuário não encontrado"));

        LocalDate dataAtual = LocalDate.now();

        if (dto.getDataDespesa().isAfter(dataAtual)){
            throw new DatasAndUserInvalidosException("Data futura é inválida");
        }

        Despesa despesa = new Despesa(usuario, dto.getCategoriaDespesas(), dto.getValorGasto(), dto.getDataDespesa(),
                dto.getDescricao());

        Despesa despesaSalva = despesasRepository.save(despesa);

        DespesaRespostaDto respostaDto = new DespesaRespostaDto(despesaSalva.getId(), despesaSalva.getCategoriaDespesas(),
                despesaSalva.getValorGasto(),
                despesaSalva.getDataDespesa(), despesaSalva.getDescricao());

        return respostaDto;
    }

    public List<DespesaRespostaDto> listarDespesasPorUsuario(Long usuarioId){
        List<Despesa> listaDespesa = despesasRepository.findAllByUsuarioId(usuarioId);

        List<DespesaRespostaDto> respostaDtos = listaDespesa.stream().map(despesa -> new DespesaRespostaDto(despesa.getId(),
                despesa.getCategoriaDespesas(), despesa.getValorGasto(), despesa.getDataDespesa(), despesa.getDescricao())).toList();

        return respostaDtos;

    }

    public DespesaRespostaDto buscarDespesaPeloId(Long idDespesa, Long idUsuario){
        Despesa despesa = despesasRepository.findByIdAndUsuarioId(idDespesa, idUsuario).orElseThrow(() ->
                new DespesaNaoEncontradaException("Despesa não encontrada."));

        DespesaRespostaDto respostaDto = new DespesaRespostaDto(despesa.getId(), despesa.getCategoriaDespesas(), despesa.getValorGasto(),
                despesa.getDataDespesa(),
                despesa.getDescricao());

        return respostaDto;

    }

    public DespesaRespostaDto atualizarDespesa (Long idDespesa, Long idUsuario,DespesaDto dto){
        Despesa despesa = despesasRepository.findByIdAndUsuarioId(idDespesa, idUsuario).orElseThrow(() ->
                new DespesaNaoEncontradaException("Despesa não encontrada."));

        LocalDate dataAtual = LocalDate.now();

        if (dto.getDataDespesa().isAfter(dataAtual)){
            throw  new DatasAndUserInvalidosException("Data futura é inválida");
        }

        despesa.setCategoriaDespesas(dto.getCategoriaDespesas());
        despesa.setDataDespesa(dto.getDataDespesa());
        despesa.setValorGasto(dto.getValorGasto());
        despesa.setDescricao(dto.getDescricao());

        Despesa despesaSalva =  despesasRepository.save(despesa);

        DespesaRespostaDto respostaDto = new DespesaRespostaDto(despesaSalva.getId(), despesaSalva.getCategoriaDespesas(),
                despesaSalva.getValorGasto(), despesaSalva.getDataDespesa(), despesaSalva.getDescricao());

        return respostaDto;
    }

    public boolean excluirDespesa(Long idDespesa, Long idUsuario){
        Despesa despesa = despesasRepository.findByIdAndUsuarioId(idDespesa, idUsuario).orElseThrow(() ->
                new DespesaNaoEncontradaException("Despesa não encontrada."));

        despesasRepository.delete(despesa);

        return true;
    }

}

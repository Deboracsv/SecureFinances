package br.com.securefinances.repository;

import br.com.securefinances.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReceitaRepository extends JpaRepository<Receita, Long> {
    List<Receita> findAllByUsuarioId(Long usuarioId); // Buscar receitas de usuario
    Optional<Receita> findByIdAndUsuarioId(Long id, Long usuarioId);
    List<Receita> findByUsuarioIdAndDataRecebimentoBetween(Long idUsuario, LocalDate dataInicio, LocalDate dataFinal);


}

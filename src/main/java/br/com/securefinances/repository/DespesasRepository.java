package br.com.securefinances.repository;

import br.com.securefinances.model.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DespesasRepository extends JpaRepository<Despesa, Long> {
    List<Despesa> findAllByUsuarioId(Long usuarioId);
    Optional<Despesa> findByIdAndUsuarioId(Long id, Long usuarioId);
}

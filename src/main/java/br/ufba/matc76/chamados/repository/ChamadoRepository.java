package br.ufba.matc76.chamados.repository;

import java.util.List;

import br.ufba.matc76.chamados.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findBySetorIgnoreCase(String setor);
    List<Chamado> findByPrioridadeIgnoreCase(String prioridade);
    List<Chamado> findByTituloContainingIgnoreCase(String titulo);
}

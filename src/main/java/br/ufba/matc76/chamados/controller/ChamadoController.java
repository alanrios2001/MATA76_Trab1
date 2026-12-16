package br.ufba.matc76.chamados.controller;

import java.util.List;
import java.util.Map;

import br.ufba.matc76.chamados.dto.ChamadoEntradaDTO;
import br.ufba.matc76.chamados.dto.ChamadoSaidaDTO;
import br.ufba.matc76.chamados.model.Chamado;
import br.ufba.matc76.chamados.repository.ChamadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ChamadoSaidaDTO> listar() {
        return repository.findAll().stream().map(ChamadoSaidaDTO::de).toList();
    }

    @GetMapping("/{id}")
    public ChamadoSaidaDTO buscarPorId(@PathVariable Long id) {
        return ChamadoSaidaDTO.de(obter(id));
    }

    @GetMapping("/setor")
    public List<ChamadoSaidaDTO> buscarPorSetor(@RequestParam String nome) {
        return repository.findBySetorIgnoreCase(nome).stream().map(ChamadoSaidaDTO::de).toList();
    }

    @GetMapping("/prioridade")
    public List<ChamadoSaidaDTO> buscarPorPrioridade(@RequestParam String nivel) {
        return repository.findByPrioridadeIgnoreCase(nivel).stream().map(ChamadoSaidaDTO::de).toList();
    }

    @GetMapping("/busca")
    public List<ChamadoSaidaDTO> buscarPorTitulo(@RequestParam String texto) {
        return repository.findByTituloContainingIgnoreCase(texto).stream().map(ChamadoSaidaDTO::de).toList();
    }

    @GetMapping("/criticos")
    public List<ChamadoSaidaDTO> listarCriticos() {
        return repository.findAll().stream()
            .filter(chamado -> chamado.getPrioridade().equals("ALTA")
                && !chamado.getStatus().equals("RESOLVIDO"))
            .map(ChamadoSaidaDTO::de).toList();
    }

    @GetMapping("/resumo")
    public Map<String, Long> resumir() {
        List<Chamado> chamados = repository.findAll();
        return Map.of(
            "abertos", chamados.stream().filter(c -> c.getStatus().equals("ABERTO")).count(),
            "emAndamento", chamados.stream().filter(c -> c.getStatus().equals("EM_ANDAMENTO")).count(),
            "resolvidos", chamados.stream().filter(c -> c.getStatus().equals("RESOLVIDO")).count(),
            "total", (long) chamados.size()
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChamadoSaidaDTO cadastrar(@RequestBody ChamadoEntradaDTO chamado) {
        validar(chamado);
        Chamado novo = new Chamado(chamado.titulo(), chamado.solicitante(),
            chamado.setor(), chamado.prioridade(), chamado.status());
        return ChamadoSaidaDTO.de(repository.save(novo));
    }

    @PutMapping("/{id}")
    public ChamadoSaidaDTO atualizar(@PathVariable Long id, @RequestBody ChamadoEntradaDTO dto) {
        Chamado chamado = obter(id);
        validar(dto);
        chamado.setTitulo(dto.titulo());
        chamado.setSolicitante(dto.solicitante());
        chamado.setSetor(dto.setor());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());
        return ChamadoSaidaDTO.de(repository.save(chamado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.delete(obter(id));
        return ResponseEntity.noContent().build();
    }

    private Chamado obter(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado nao encontrado"));
    }

    private void validar(ChamadoEntradaDTO chamado) {
        if (chamado.titulo() == null || chamado.titulo().isBlank()
                || chamado.solicitante() == null || chamado.solicitante().isBlank()
                || chamado.setor() == null || chamado.setor().isBlank()
                || chamado.prioridade() == null
                || !List.of("BAIXA", "MEDIA", "ALTA").contains(chamado.prioridade())
                || chamado.status() == null
                || !List.of("ABERTO", "EM_ANDAMENTO", "RESOLVIDO").contains(chamado.status())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha os campos com valores validos");
        }
    }
}

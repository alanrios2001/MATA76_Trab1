package br.ufba.matc76.chamados.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.ufba.matc76.chamados.model.Chamado;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final List<Chamado> chamados = new ArrayList<>(List.of(
        new Chamado(1L, "Computador nao liga", "Ana Souza", "Financeiro", "ALTA", "ABERTO"),
        new Chamado(2L, "Impressora sem tinta", "Bruno Lima", "RH", "BAIXA", "ABERTO"),
        new Chamado(3L, "Rede indisponivel", "Carla Santos", "Vendas", "ALTA", "EM_ANDAMENTO"),
        new Chamado(4L, "Conta de acesso bloqueada", "Diego Alves", "Financeiro", "MEDIA", "RESOLVIDO"),
        new Chamado(5L, "Computador lento", "Elisa Costa", "Marketing", "MEDIA", "EM_ANDAMENTO"),
        new Chamado(6L, "Impressora nao conecta", "Felipe Rocha", "Financeiro", "ALTA", "RESOLVIDO"),
        new Chamado(7L, "Troca de teclado", "Gabriela Dias", "RH", "BAIXA", "RESOLVIDO"),
        new Chamado(8L, "Sem acesso ao e-mail", "Hugo Martins", "Vendas", "ALTA", "ABERTO"),
        new Chamado(9L, "Wi-Fi instavel", "Isabela Melo", "Marketing", "MEDIA", "ABERTO"),
        new Chamado(10L, "Instalar impressora", "Joao Pereira", "TI", "BAIXA", "EM_ANDAMENTO")
    ));
    private long proximoId = 11L;

    @GetMapping
    public List<Chamado> listar() {
        return chamados;
    }

    @GetMapping("/{id}")
    public Chamado buscarPorId(@PathVariable Long id) {
        for (Chamado chamado : chamados) {
            if (chamado.id().equals(id)) {
                return chamado;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado nao encontrado");
    }

    @GetMapping("/setor")
    public List<Chamado> buscarPorSetor(@RequestParam String nome) {
        return chamados.stream()
            .filter(chamado -> chamado.setor().equalsIgnoreCase(nome))
            .toList();
    }

    @GetMapping("/prioridade")
    public List<Chamado> buscarPorPrioridade(@RequestParam String nivel) {
        return chamados.stream()
            .filter(chamado -> chamado.prioridade().equalsIgnoreCase(nivel))
            .toList();
    }

    @GetMapping("/busca")
    public List<Chamado> buscarPorTitulo(@RequestParam String texto) {
        return chamados.stream()
            .filter(chamado -> chamado.titulo().toLowerCase().contains(texto.toLowerCase()))
            .toList();
    }

    @GetMapping("/criticos")
    public List<Chamado> listarCriticos() {
        return chamados.stream()
            .filter(chamado -> chamado.prioridade().equals("ALTA")
                && !chamado.status().equals("RESOLVIDO"))
            .toList();
    }

    @GetMapping("/resumo")
    public Map<String, Long> resumir() {
        return Map.of(
            "abertos", chamados.stream().filter(c -> c.status().equals("ABERTO")).count(),
            "emAndamento", chamados.stream().filter(c -> c.status().equals("EM_ANDAMENTO")).count(),
            "resolvidos", chamados.stream().filter(c -> c.status().equals("RESOLVIDO")).count(),
            "total", (long) chamados.size()
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Chamado cadastrar(@RequestBody Chamado chamado) {
        if (chamado.titulo() == null || chamado.titulo().isBlank()
                || chamado.solicitante() == null || chamado.solicitante().isBlank()
                || chamado.setor() == null || chamado.setor().isBlank()
                || chamado.prioridade() == null
                || !List.of("BAIXA", "MEDIA", "ALTA").contains(chamado.prioridade())
                || chamado.status() == null
                || !List.of("ABERTO", "EM_ANDAMENTO", "RESOLVIDO").contains(chamado.status())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha os campos com valores validos");
        }
        Chamado novo = new Chamado(proximoId++, chamado.titulo(), chamado.solicitante(),
            chamado.setor(), chamado.prioridade(), chamado.status());
        chamados.add(novo);
        return novo;
    }
}

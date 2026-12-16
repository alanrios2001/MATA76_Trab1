package br.ufba.matc76.chamados.config;

import br.ufba.matc76.chamados.model.Chamado;
import br.ufba.matc76.chamados.repository.ChamadoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {
    @Bean
    CommandLineRunner carregarChamados(ChamadoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Chamado("Computador nao liga", "Ana Souza", "Financeiro", "ALTA", "ABERTO"));
                repository.save(new Chamado("Impressora sem tinta", "Bruno Lima", "RH", "BAIXA", "ABERTO"));
                repository.save(new Chamado("Rede indisponivel", "Carla Santos", "Vendas", "ALTA", "EM_ANDAMENTO"));
                repository.save(new Chamado("Conta de acesso bloqueada", "Diego Alves", "Financeiro", "MEDIA", "RESOLVIDO"));
                repository.save(new Chamado("Computador lento", "Elisa Costa", "Marketing", "MEDIA", "EM_ANDAMENTO"));
                repository.save(new Chamado("Impressora nao conecta", "Felipe Rocha", "Financeiro", "ALTA", "RESOLVIDO"));
                repository.save(new Chamado("Troca de teclado", "Gabriela Dias", "RH", "BAIXA", "RESOLVIDO"));
                repository.save(new Chamado("Sem acesso ao e-mail", "Hugo Martins", "Vendas", "ALTA", "ABERTO"));
                repository.save(new Chamado("Wi-Fi instavel", "Isabela Melo", "Marketing", "MEDIA", "ABERTO"));
                repository.save(new Chamado("Instalar impressora", "Joao Pereira", "TI", "BAIXA", "EM_ANDAMENTO"));
            }
        };
    }
}

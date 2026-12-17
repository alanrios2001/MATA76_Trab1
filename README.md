# API de chamados de suporte técnico — Trabalho 02

## Como executar

É necessário ter JDK 25, JAVA_HOME configurado e Docker em execução.

Na primeira execução, crie o banco:

```cmd
docker run -d --name mata76-db -e POSTGRES_DB=mata76 -e POSTGRES_USER=mata76 -e POSTGRES_PASSWORD=mata76 -p 5433:5432 -v mata76_pgdata:/var/lib/postgresql/data postgres:17
```

Se o contêiner já existir, use docker start mata76-db.

A conexão fica em src/main/resources/application.properties: banco mata76, porta 5433, usuário e senha mata76. Ajuste esses valores se usar outro banco.

Na pasta do projeto, execute no Windows:

```cmd
.\mvnw.cmd spring-boot:run
```

No Linux/macOS:

```cmd
chmod +x mvnw
./mvnw spring-boot:run
```
A API fica em http://localhost:8080/chamados. Para encerrar, pressione Ctrl+C. Para parar o banco, use docker stop mata76-db.

O roteiro está em [requisicoes.http](requisicoes.http) e os resultados em [EVIDENCIAS.md](EVIDENCIAS.md).

## Quais alterações foram realizadas em relação ao Trabalho 01?

A lista em memória foi substituída pelo PostgreSQL. Foram criados a entidade JPA, o Repository e os DTOs, além das operações PUT e DELETE. Os oito endpoints anteriores foram mantidos. Os dez chamados fictícios são inseridos somente quando a tabela está vazia.

A versão do Trabalho 01 está na tag trabalho-1.

## Como o Spring Data JPA e o Repository substituíram a lista?

O ChamadoRepository estende JpaRepository<Chamado, Long>. O Spring fornece métodos como findAll(), findById(), save() e delete(). O Controller recebe o Repository pelo construtor e usa esses métodos para acessar o banco.

Os filtros usam consultas derivadas, como findBySetorIgnoreCase(). Para críticos e resumo, os dados vêm de findAll() e são filtrados e contados com streams, como no Trabalho 01.

## Como funciona a persistência no PostgreSQL?

A classe Chamado usa @Entity e representa a tabela chamados. O Hibernate faz o mapeamento entre os objetos Java e os registros. O ID é gerado pelo banco com @GeneratedValue.

Os dados continuam no PostgreSQL após reiniciar a API. A configuração ddl-auto=update cria ou ajusta a tabela, e o volume Docker mantém os arquivos do banco.

## Qual é a diferença entre entidade JPA e DTO?

A entidade representa os dados persistidos e contém as anotações JPA. O DTO define os dados recebidos ou devolvidos pela API.

ChamadoEntradaDTO recebe os cinco campos editáveis, sem ID. ChamadoSaidaDTO retorna esses campos e o ID. O método de() faz a conversão da entidade para o DTO de saída.

## Como funcionam a atualização e a exclusão?

O PUT busca o chamado pelo ID, altera os cinco campos e salva a mesma entidade, mantendo o ID. Retorna HTTP 200.

O DELETE busca o chamado e chama repository.delete(). Retorna HTTP 204, sem corpo. GET por ID, PUT e DELETE retornam 404 quando o chamado não existe. O POST continua retornando 201.

As validações do Trabalho 01 foram mantidas no POST e aplicadas ao PUT: campos obrigatórios, prioridade BAIXA, MEDIA ou ALTA e status ABERTO, EM_ANDAMENTO ou RESOLVIDO. Dados inválidos retornam 400.

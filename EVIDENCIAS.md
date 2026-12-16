# Evidências dos testes — Trabalho 02

Execução em 16/12/2026, com JDK 25, Spring Boot 4.1.1 e PostgreSQL 17.11. Compilação: mvnw.cmd -B clean package, com BUILD SUCCESS.

O banco começou com 11 registros: dez chamados iniciais e um cadastro anterior (ID 15). As requisições seguem o roteiro de [requisicoes.http](requisicoes.http), usando os IDs retornados nesta execução.

## 1. Listagem

GET http://localhost:8080/chamados

HTTP 200. Retornou os 11 chamados do banco.

[
  {"id": 15, "titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"},
  {"id": 1, "titulo": "Computador nao liga", "solicitante": "Ana Souza", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"},
  {"id": 2, "titulo": "Impressora sem tinta", "solicitante": "Bruno Lima", "setor": "RH", "prioridade": "BAIXA", "status": "ABERTO"},
  {"id": 3, "titulo": "Rede indisponivel", "solicitante": "Carla Santos", "setor": "Vendas", "prioridade": "ALTA", "status": "EM_ANDAMENTO"},
  {"id": 4, "titulo": "Conta de acesso bloqueada", "solicitante": "Diego Alves", "setor": "Financeiro", "prioridade": "MEDIA", "status": "RESOLVIDO"},
  {"id": 5, "titulo": "Computador lento", "solicitante": "Elisa Costa", "setor": "Marketing", "prioridade": "MEDIA", "status": "EM_ANDAMENTO"},
  {"id": 6, "titulo": "Impressora nao conecta", "solicitante": "Felipe Rocha", "setor": "Financeiro", "prioridade": "ALTA", "status": "RESOLVIDO"},
  {"id": 7, "titulo": "Troca de teclado", "solicitante": "Gabriela Dias", "setor": "RH", "prioridade": "BAIXA", "status": "RESOLVIDO"},
  {"id": 8, "titulo": "Sem acesso ao e-mail", "solicitante": "Hugo Martins", "setor": "Vendas", "prioridade": "ALTA", "status": "ABERTO"},
  {"id": 9, "titulo": "Wi-Fi instavel", "solicitante": "Isabela Melo", "setor": "Marketing", "prioridade": "MEDIA", "status": "ABERTO"},
  {"id": 10, "titulo": "Instalar impressora", "solicitante": "Joao Pereira", "setor": "TI", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}
]

## 2. Consulta por ID

GET http://localhost:8080/chamados/1

HTTP 200. Retornou o chamado de ID 1.

{"id": 1, "titulo": "Computador nao liga", "solicitante": "Ana Souza", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"}

## 3. Filtro por setor

GET http://localhost:8080/chamados/setor?nome=fInAnCeIrO

HTTP 200. Retornou os IDs 1, 4 e 6, ignorando maiúsculas e minúsculas.

[
  {"id": 1, "titulo": "Computador nao liga", "solicitante": "Ana Souza", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"},
  {"id": 4, "titulo": "Conta de acesso bloqueada", "solicitante": "Diego Alves", "setor": "Financeiro", "prioridade": "MEDIA", "status": "RESOLVIDO"},
  {"id": 6, "titulo": "Impressora nao conecta", "solicitante": "Felipe Rocha", "setor": "Financeiro", "prioridade": "ALTA", "status": "RESOLVIDO"}
]

## 4. Filtro por prioridade

GET http://localhost:8080/chamados/prioridade?nivel=alta

HTTP 200. Retornou os IDs 1, 3, 6 e 8, de prioridade ALTA.

[
  {"id": 1, "titulo": "Computador nao liga", "solicitante": "Ana Souza", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"},
  {"id": 3, "titulo": "Rede indisponivel", "solicitante": "Carla Santos", "setor": "Vendas", "prioridade": "ALTA", "status": "EM_ANDAMENTO"},
  {"id": 6, "titulo": "Impressora nao conecta", "solicitante": "Felipe Rocha", "setor": "Financeiro", "prioridade": "ALTA", "status": "RESOLVIDO"},
  {"id": 8, "titulo": "Sem acesso ao e-mail", "solicitante": "Hugo Martins", "setor": "Vendas", "prioridade": "ALTA", "status": "ABERTO"}
]

## 5. Busca por título

GET http://localhost:8080/chamados/busca?texto=IMPRESSORA

HTTP 200. Retornou os IDs 2, 6 e 10, com impressora no título.

[
  {"id": 2, "titulo": "Impressora sem tinta", "solicitante": "Bruno Lima", "setor": "RH", "prioridade": "BAIXA", "status": "ABERTO"},
  {"id": 6, "titulo": "Impressora nao conecta", "solicitante": "Felipe Rocha", "setor": "Financeiro", "prioridade": "ALTA", "status": "RESOLVIDO"},
  {"id": 10, "titulo": "Instalar impressora", "solicitante": "Joao Pereira", "setor": "TI", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}
]

## 6. Chamados críticos

GET http://localhost:8080/chamados/criticos

HTTP 200. Retornou os IDs 1, 3 e 8, de prioridade ALTA e não resolvidos.

[
  {"id": 1, "titulo": "Computador nao liga", "solicitante": "Ana Souza", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"},
  {"id": 3, "titulo": "Rede indisponivel", "solicitante": "Carla Santos", "setor": "Vendas", "prioridade": "ALTA", "status": "EM_ANDAMENTO"},
  {"id": 8, "titulo": "Sem acesso ao e-mail", "solicitante": "Hugo Martins", "setor": "Vendas", "prioridade": "ALTA", "status": "ABERTO"}
]

## 7. Resumo por status

GET http://localhost:8080/chamados/resumo

HTTP 200. Contou 4 abertos, 4 em andamento e 3 resolvidos.

{"resolvidos": 3, "emAndamento": 4, "total": 11, "abertos": 4}

## 8. Cadastro

POST http://localhost:8080/chamados
Content-Type: application/json

{"titulo": "Impressora travada", "solicitante": "Marina Oliveira", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"}

HTTP 201. Criou o chamado com ID 16.

{"id": 16, "titulo": "Impressora travada", "solicitante": "Marina Oliveira", "setor": "Financeiro", "prioridade": "ALTA", "status": "ABERTO"}

## 9. Atualização

PUT http://localhost:8080/chamados/16
Content-Type: application/json

{"titulo": "Impressora reparada", "solicitante": "Marina Oliveira", "setor": "TI", "prioridade": "BAIXA", "status": "RESOLVIDO"}

HTTP 200. Alterou os dados e manteve o ID 16.

{"id": 16, "titulo": "Impressora reparada", "solicitante": "Marina Oliveira", "setor": "TI", "prioridade": "BAIXA", "status": "RESOLVIDO"}

## 10. Consulta após atualização

GET http://localhost:8080/chamados/16

HTTP 200. Confirmou os dados alterados pelo PUT.

{"id": 16, "titulo": "Impressora reparada", "solicitante": "Marina Oliveira", "setor": "TI", "prioridade": "BAIXA", "status": "RESOLVIDO"}

## 11. Exclusão

DELETE http://localhost:8080/chamados/16

HTTP 204. Removeu o chamado, sem corpo de resposta.

## 12. Consulta do chamado excluído

GET http://localhost:8080/chamados/16

HTTP 404. O chamado excluído não foi encontrado.

{"timestamp": "2026-12-16T20:47:36.686Z", "status": 404, "error": "Not Found", "path": "/chamados/16"}

## 13. Atualização de ID inexistente

PUT http://localhost:8080/chamados/16
Content-Type: application/json

{"titulo": "Impressora reparada", "solicitante": "Marina Oliveira", "setor": "TI", "prioridade": "BAIXA", "status": "RESOLVIDO"}

HTTP 404. Não criou outro registro para o ID inexistente.

{"timestamp": "2026-12-16T20:47:36.693Z", "status": 404, "error": "Not Found", "path": "/chamados/16"}

## 14. Exclusão de ID inexistente

DELETE http://localhost:8080/chamados/16

HTTP 404. O chamado já havia sido excluído.

{"timestamp": "2026-12-16T20:47:36.698Z", "status": 404, "error": "Not Found", "path": "/chamados/16"}

## 15. Cadastro inválido

POST http://localhost:8080/chamados
Content-Type: application/json

{"titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "URGENTE", "status": "ABERTO"}

HTTP 400. Rejeitou a prioridade URGENTE.

{"timestamp": "2026-12-16T20:47:36.702Z", "status": 400, "error": "Bad Request", "path": "/chamados"}

## 16. Busca sem resultado

GET http://localhost:8080/chamados/busca?texto=projetor

HTTP 200. Retornou lista vazia.

[]

## 17. Cadastro para verificar a persistência

POST http://localhost:8080/chamados
Content-Type: application/json

{"titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}

HTTP 201. Criou o chamado com ID 17.

{"id": 17, "titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}

## 18. Consulta antes de reiniciar

GET http://localhost:8080/chamados/17

HTTP 200. O chamado estava disponível antes do reinício.

{"id": 17, "titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}

## 19. Consulta após reiniciar

A API foi encerrada após a consulta anterior e iniciada novamente. O PostgreSQL continuou ativo.

GET http://localhost:8080/chamados/17

HTTP 200. O mesmo chamado continuou disponível depois do reinício.

{"id": 17, "titulo": "Computador sem som", "solicitante": "Pedro Silva", "setor": "RH", "prioridade": "BAIXA", "status": "EM_ANDAMENTO"}

## 20. Resumo após reiniciar

GET http://localhost:8080/chamados/resumo

HTTP 200. Manteve 12 registros, sem repetir a carga inicial.

{"emAndamento": 5, "resolvidos": 3, "abertos": 4, "total": 12}

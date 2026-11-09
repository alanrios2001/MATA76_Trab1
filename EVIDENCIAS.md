# Evidências dos testes

Requisições executadas em 09/11/2026, com a aplicação compilada e em execução local na porta 8080. As respostas abaixo foram obtidas da API; o JSON foi apenas formatado para leitura.

Ambiente: JDK 25, Spring Boot 4.1.1 e Maven Wrapper. Compilação: `mvnw.cmd -B clean package` concluída com `BUILD SUCCESS`. Execução dos testes: `java -jar target/chamados-0.0.1-SNAPSHOT.jar`.

Para reproduzir, inicie a aplicação com os dados iniciais e execute [requisicoes.http](requisicoes.http) na ordem indicada. Não reinicie entre as requisições. Nos erros, o campo `timestamp` muda a cada execução; a ordem das propriedades JSON também pode variar.

## 1. Listar os 10 chamados iniciais

Requisição:

```http
GET http://localhost:8080/chamados
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 1,
    "titulo": "Computador nao liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Impressora sem tinta",
    "solicitante": "Bruno Lima",
    "setor": "RH",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Rede indisponivel",
    "solicitante": "Carla Santos",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 4,
    "titulo": "Conta de acesso bloqueada",
    "solicitante": "Diego Alves",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Computador lento",
    "solicitante": "Elisa Costa",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Impressora nao conecta",
    "solicitante": "Felipe Rocha",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 7,
    "titulo": "Troca de teclado",
    "solicitante": "Gabriela Dias",
    "setor": "RH",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Sem acesso ao e-mail",
    "solicitante": "Hugo Martins",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 9,
    "titulo": "Wi-Fi instavel",
    "solicitante": "Isabela Melo",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 10,
    "titulo": "Instalar impressora",
    "solicitante": "Joao Pereira",
    "setor": "TI",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  }
]
```

Retornou os 10 chamados iniciais, com IDs distintos e setores, prioridades e status variados.

## 2. Consultar um chamado pelo ID

Requisição:

```http
GET http://localhost:8080/chamados/1
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "id": 1,
  "titulo": "Computador nao liga",
  "solicitante": "Ana Souza",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

Retornou somente o chamado de ID 1.

## 3. Filtrar setor com letras misturadas

Requisição:

```http
GET http://localhost:8080/chamados/setor?nome=fInAnCeIrO
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 1,
    "titulo": "Computador nao liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Conta de acesso bloqueada",
    "solicitante": "Diego Alves",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 6,
    "titulo": "Impressora nao conecta",
    "solicitante": "Felipe Rocha",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  }
]
```

Retornou os IDs 1, 4 e 6 do Financeiro, ignorando as diferenças entre maiúsculas e minúsculas.

## 4. Filtrar prioridade em minusculas

Requisição:

```http
GET http://localhost:8080/chamados/prioridade?nivel=alta
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 1,
    "titulo": "Computador nao liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Rede indisponivel",
    "solicitante": "Carla Santos",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Impressora nao conecta",
    "solicitante": "Felipe Rocha",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Sem acesso ao e-mail",
    "solicitante": "Hugo Martins",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "ABERTO"
  }
]
```

Retornou os quatro chamados de prioridade ALTA.

## 5. Buscar parte do titulo em maiusculas

Requisição:

```http
GET http://localhost:8080/chamados/busca?texto=IMPRESSORA
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 2,
    "titulo": "Impressora sem tinta",
    "solicitante": "Bruno Lima",
    "setor": "RH",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 6,
    "titulo": "Impressora nao conecta",
    "solicitante": "Felipe Rocha",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 10,
    "titulo": "Instalar impressora",
    "solicitante": "Joao Pereira",
    "setor": "TI",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  }
]
```

Retornou os IDs 2, 6 e 10, com títulos contendo 'impressora'.

## 6. Alta prioridade ainda nao resolvidos

Requisição:

```http
GET http://localhost:8080/chamados/criticos
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 1,
    "titulo": "Computador nao liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Rede indisponivel",
    "solicitante": "Carla Santos",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 8,
    "titulo": "Sem acesso ao e-mail",
    "solicitante": "Hugo Martins",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "ABERTO"
  }
]
```

Retornou os IDs 1, 3 e 8. Todos têm prioridade ALTA e estão abertos ou em andamento.

## 7. Quantidades iniciais por status

Requisição:

```http
GET http://localhost:8080/chamados/resumo
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "abertos": 4,
  "total": 10,
  "emAndamento": 3,
  "resolvidos": 3
}
```

Contou 4 abertos, 3 em andamento e 3 resolvidos, somando os 10 chamados iniciais.

## 8. Busca sem correspondencia

Requisição:

```http
GET http://localhost:8080/chamados/busca?texto=projetor
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[]
```

Nenhum título contém projetor. O retorno foi HTTP 200 com lista vazia.

## 9. Setor sem correspondencia

Requisição:

```http
GET http://localhost:8080/chamados/setor?nome=Juridico
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[]
```

Nenhum chamado pertence ao setor Jurídico. O retorno foi HTTP 200 com lista vazia.

## 10. ID inexistente

Requisição:

```http
GET http://localhost:8080/chamados/999
```

Resposta:

```http
HTTP/1.1 404
Content-Type: application/json
```

```json
{
  "timestamp": "2026-11-09T16:01:16.674Z",
  "status": 404,
  "error": "Not Found",
  "path": "/chamados/999"
}
```

O chamado de ID 999 não existe. A API respondeu com HTTP 404.

## 11. Cadastrar um chamado (ID gerado: 11)

Requisição:

```http
POST http://localhost:8080/chamados
Content-Type: application/json

{
  "titulo": "Impressora travada",
  "solicitante": "Marina Oliveira",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

Resposta:

```http
HTTP/1.1 201
Content-Type: application/json
```

```json
{
  "id": 11,
  "titulo": "Impressora travada",
  "solicitante": "Marina Oliveira",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

O chamado foi criado com HTTP 201 e recebeu o ID 11.

## 12. Verificar o chamado cadastrado

Requisição:

```http
GET http://localhost:8080/chamados/11
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "id": 11,
  "titulo": "Impressora travada",
  "solicitante": "Marina Oliveira",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

A consulta recuperou o chamado de ID 11 com todos os dados enviados no POST.

## 13. Verificar resumo apos o cadastro

Requisição:

```http
GET http://localhost:8080/chamados/resumo
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "abertos": 5,
  "total": 11,
  "emAndamento": 3,
  "resolvidos": 3
}
```

O cadastro aumentou os abertos de 4 para 5 e o total de 10 para 11.

## 14. Verificar novo chamado entre os criticos

Requisição:

```http
GET http://localhost:8080/chamados/criticos
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
[
  {
    "id": 1,
    "titulo": "Computador nao liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Rede indisponivel",
    "solicitante": "Carla Santos",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 8,
    "titulo": "Sem acesso ao e-mail",
    "solicitante": "Hugo Martins",
    "setor": "Vendas",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 11,
    "titulo": "Impressora travada",
    "solicitante": "Marina Oliveira",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  }
]
```

O ID 11 passou a aparecer na lista de críticos porque tem prioridade ALTA e status ABERTO.

## 15. Tentar cadastrar com prioridade invalida (HTTP 400)

Requisição:

```http
POST http://localhost:8080/chamados
Content-Type: application/json

{
  "titulo": "Computador sem som",
  "solicitante": "Pedro Silva",
  "setor": "RH",
  "prioridade": "URGENTE",
  "status": "ABERTO"
}
```

Resposta:

```http
HTTP/1.1 400
Content-Type: application/json
```

```json
{
  "timestamp": "2026-11-09T16:01:16.792Z",
  "status": 400,
  "error": "Bad Request",
  "path": "/chamados"
}
```

URGENTE não é uma prioridade permitida. O cadastro foi rejeitado com HTTP 400, sem inserir dados nem consumir um ID.

## 16. ID enviado pelo cliente e ignorado (ID gerado: 12)

Requisição:

```http
POST http://localhost:8080/chamados
Content-Type: application/json

{
  "id": 1,
  "titulo": "Computador sem som",
  "solicitante": "Pedro Silva",
  "setor": "RH",
  "prioridade": "BAIXA",
  "status": "EM_ANDAMENTO"
}
```

Resposta:

```http
HTTP/1.1 201
Content-Type: application/json
```

```json
{
  "id": 12,
  "titulo": "Computador sem som",
  "solicitante": "Pedro Silva",
  "setor": "RH",
  "prioridade": "BAIXA",
  "status": "EM_ANDAMENTO"
}
```

O ID 1 enviado no JSON foi desconsiderado. O servidor gerou o ID 12 e retornou HTTP 201, preservando o chamado original.

## 17. Verificar o segundo chamado cadastrado

Requisição:

```http
GET http://localhost:8080/chamados/12
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "id": 12,
  "titulo": "Computador sem som",
  "solicitante": "Pedro Silva",
  "setor": "RH",
  "prioridade": "BAIXA",
  "status": "EM_ANDAMENTO"
}
```

A consulta recuperou o segundo cadastro com ID 12 e status EM_ANDAMENTO.

## 18. Resumo final: 5 abertos, 4 em andamento, 3 resolvidos, total 12

Requisição:

```http
GET http://localhost:8080/chamados/resumo
```

Resposta:

```http
HTTP/1.1 200
Content-Type: application/json
```

```json
{
  "abertos": 5,
  "total": 12,
  "emAndamento": 4,
  "resolvidos": 3
}
```

O resumo terminou com 5 abertos, 4 em andamento, 3 resolvidos e total de 12. O cadastro inválido não alterou as contagens.

## Verificação após reiniciar

Depois das 18 requisições, a aplicação foi encerrada e iniciada novamente. `GET /chamados/resumo` voltou a retornar HTTP 200 com o JSON abaixo, e `GET /chamados/11` retornou HTTP 404. Isso confirma que os cadastros existiam apenas na memória.

```json
{
  "total": 10,
  "abertos": 4,
  "resolvidos": 3,
  "emAndamento": 3
}
```

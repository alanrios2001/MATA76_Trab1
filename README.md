# API de chamados de suporte técnico

## Como executar

É necessário ter o JDK 25 instalado e configurado no `JAVA_HOME`. Na pasta do projeto, execute:

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux/macOS:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

Acesse `http://localhost:8080/chamados` para listar os chamados. Para encerrar a aplicação, pressione `Ctrl+C` no terminal.

## Como o Spring Boot recebe e processa requisições HTTP

Ao iniciar a aplicação, o Spring Boot disponibiliza um servidor HTTP na porta 8080. Quando uma requisição chega, o Spring identifica o método do Controller que corresponde ao caminho e ao verbo HTTP. Por exemplo, `GET /chamados` executa o método de listagem. O resultado é devolvido ao cliente como uma resposta HTTP.

## Função do Controller

O Controller recebe as requisições, acessa os parâmetros ou o corpo enviado e devolve os resultados. Neste projeto, o `ChamadoController` também guarda a lista em memória, realiza as buscas e cadastra novos chamados. As anotações `@GetMapping` e `@PostMapping` definem quais métodos atendem cada operação.

## Conversão entre objetos Java e JSON

O Spring utiliza a biblioteca Jackson para fazer essa conversão automaticamente. No POST, `@RequestBody` permite transformar o JSON recebido em um objeto `Chamado`, processo chamado desserialização. Quando o Controller retorna um objeto, uma lista ou um mapa, eles são convertidos em JSON para a resposta, processo chamado serialização.

## Armazenamento em memória

Os chamados ficam em uma `ArrayList`, na memória do processo Java. Como os dados não são gravados em arquivo ou banco de dados, os novos cadastros são perdidos quando a aplicação é encerrada. Ao reiniciar, a lista é criada novamente com os 10 chamados fictícios e o contador de IDs volta para 11.

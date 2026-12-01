# FilmeStore API

API REST de uma loja de filmes digitais, feita em Java com Spring Boot. Cadastra clientes, lista o
catálogo, monta pedidos e processa pagamentos por Pix, cartão de crédito ou cartão de débito.

É o back-end do projeto Makeila Filmes, que tem um front-end em React separado.

## Tecnologias

- Java 17
- Spring Boot 3.3 (Spring Web)
- Maven
- Catálogo lido de um arquivo CSV; clientes e pedidos ficam em memória (sem banco de dados)

## Arquitetura

```
src/main/java/com/filmestore/
├── controller/   endpoints REST (clientes, produtos, pedidos, pagamentos)
├── service/      regras de negócio dos pedidos e do catálogo
├── repository/   leitura do catálogo em produtos.csv
├── model/        Cliente, Produto, Pedido, ItemPedido
│   └── pagamento/  interface IPagamento e as formas de pagamento
├── enums/        StatusPedido, StatusPagamento
└── exception/    tratamento global de erros
```

As formas de pagamento implementam a interface `IPagamento`, então incluir uma nova (boleto, por
exemplo) não exige mudar o pedido: polimorfismo e o princípio aberto/fechado na prática.

## Endpoints

| Método | Rota | O que faz |
| --- | --- | --- |
| GET | `/api/produtos` | Lista os filmes do catálogo |
| GET | `/api/produtos/{id}` | Busca um filme |
| GET | `/clientes` | Lista os clientes |
| GET | `/clientes/{id}` | Busca um cliente |
| POST | `/clientes` | Cadastra um cliente |
| PUT | `/clientes/{id}` | Atualiza um cliente |
| DELETE | `/clientes/{id}` | Remove um cliente |
| POST | `/api/pedidos` | Cria um pedido para um cliente |
| POST | `/api/pedidos/{id}/add` | Adiciona um filme ao pedido |
| GET | `/api/pedidos/{id}` | Mostra o pedido com itens e total |
| POST | `/pagamentos/{pedidoId}/pix` | Paga com Pix (corpo: `{"chavePix": "..."}`) |
| POST | `/pagamentos/{pedidoId}/cartao/credito?numeroCartao=...` | Paga com cartão de crédito |
| POST | `/pagamentos/{pedidoId}/cartao/debito?numeroCartao=...` | Paga com cartão de débito |

O arquivo [`teste.http`](teste.http) tem o fluxo completo pronto para rodar no IntelliJ ou na
extensão REST Client do VS Code.

## Como rodar

Requisitos: Java 17 e Maven.

```bash
git clone https://github.com/H3veKar/projeto-ecommerce.git
cd projeto-ecommerce
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. Exemplo:

```bash
curl http://localhost:8080/api/produtos
```

## Próximos passos

- Testes automatizados com JUnit e MockMvc
- Persistência em banco de dados (H2 ou PostgreSQL) com Spring Data JPA
- Documentação interativa com Swagger/OpenAPI

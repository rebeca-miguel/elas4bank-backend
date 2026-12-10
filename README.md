# Elas4Bank — API REST (Back-end)

> **Tecnologia que transforma, confiança que conecta**  
> Projeto Final · Equipe 05 · ElasTech (4ª edição)

API RESTful desenvolvida em **Java 21** e **Spring Boot** para o banco digital **Elas4Bank**. O sistema gerencia o ciclo completo de clientes, abertura e manutenção de contas bancárias, emissão e bloqueio de cartões de débito/crédito, movimentações financeiras (depósito, saque e transferência) com análise antifraude integrada e atendimento por assistente virtual baseada em IA generativa (**Eva**).

---

## Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Framework:** Spring Boot 3 (Spring Web, Spring Data JPA, Spring Validation)
* **Inteligência Artificial:** Spring AI integrado ao modelo via API Groq (`Eva` — Assistente Virtual)
* **Banco de Dados:** H2 Database (ambiente de desenvolvimento/testes) / PostgreSQL (produção)
* **Testes Automatizados:** JUnit 5 e Mockito
* **Build & Gerenciamento de Dependências:** Maven (`mvnw`)

---

## Arquitetura do Projeto

O projeto segue o padrão arquitetural em camadas, aplicando princípios **SOLID** e boas práticas de desenvolvimento REST:

```text
src/
├── main/
│   ├── java/com/example/elas4bank/
│   │   ├── controller/      # Controladores REST (endpoints HTTP e tratamento de requisições)
│   │   ├── service/         # Regras de negócio, antifraude, ferramentas e integração com IA
│   │   ├── repository/      # Interfaces Spring Data JPA para persistência
│   │   ├── model/           # Entidades de domínio (Cliente, Conta, Cartao, Transacao)
│   │   ├── dto/             # Objetos de transferência de dados (Requests e Responses)
│   │   └── exception/       # Tratamento global de exceções e validações
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/elas4bank/
        └── service/         # Testes unitários das regras de negócio e antifraude

# ms-produto · Microsserviço de Produtos

Microsserviço desenvolvido como projeto acadêmico no curso de **Desenvolvimento Back-end Java** da EBAC, simulando um ecossistema distribuído com o [ms-cliente](https://github.com/bdlc95/mscliente).

## Sobre o projeto

Serviço responsável pelo gerenciamento de produtos dentro de uma arquitetura de microsserviços. Cada serviço possui seu próprio banco de dados PostgreSQL, garantindo a descentralização e independência entre os domínios.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web (REST)
- OpenFeign (comunicação entre serviços)
- PostgreSQL
- Maven

## Funcionalidades

- CRUD completo de produtos via endpoints RESTful
- Comunicação síncrona com o ms-cliente via OpenFeign
- Validação customizada de dados de entrada
- Tratamento global de exceções com `@ControllerAdvice`
- Desacoplamento de entidades com padrão DTO

## Como executar

**Pré-requisitos:** Java 21, Maven, PostgreSQL

```bash
git clone https://github.com/bdlc95/msproduto.git
```

Configure o `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ms_produto_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

```bash
./mvnw spring-boot:run
```

Porta padrão: **8082**

## Repositório relacionado

- [ms-cliente](https://github.com/bdlc95/mscliente) — microsserviço de clientes (porta 8081)

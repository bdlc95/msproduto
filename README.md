Porta padrão: **8081**

## Como executar

**Pré-requisitos:** Java 21, Maven, PostgreSQL

```bash
# Clone o repositório
git clone https://github.com/bdlc95/mscliente.git

# Configure o banco no application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ms_cliente_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# Execute
./mvnw spring-boot:run
```

## Repositório relacionado

- [ms-produto](https://github.com/bdlc95/msproduto) — microsserviço de produtos (porta 8082)

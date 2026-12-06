# Spring Boot Microservices Lab

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.5-green)
![Tests](https://img.shields.io/badge/Validated_tests-4-brightgreen)

[Português](#portugues) | [English](#english)

## Portugues

### Visão geral

Projeto educacional desenvolvido a partir de um desafio da DIO,
explorando uma arquitetura de microsserviços com Java e Spring Boot.

A solução contém dois serviços independentes:
Warehouse e Storefront.

### Arquitetura

```mermaid
flowchart LR
    A[HTTP Client] --> B[Storefront :8082]
    B -->|HTTP| C[Warehouse :8081]
    D[HTTP Client] --> C
```

O Storefront consulta o catálogo de produtos do Warehouse
por comunicação HTTP síncrona.

O repositório também declara dependências para Spring AMQP,
Spring Data JPA, H2 e uma configuração Docker Compose para
RabbitMQ.

A mensageria assíncrona e a persistência completa de estoque
não foram comprovadas pelos testes desta auditoria.

[Diagrama original do desafio](./diagram.png)

### Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web e REST
- Maven
- Spring Boot Starter Test
- MockMvc e simulação de dependências HTTP
- H2, Spring Data JPA e Spring AMQP declarados
- Docker Compose para infraestrutura experimental

### Estrutura

```text
.
|-- diagram.png
|-- spring-microsservices-desafio/
|   |-- storefront/
|   |   |-- src/main/
|   |   |-- src/test/
|   |   `-- pom.xml
|   |-- warehouse/
|   |   |-- src/main/
|   |   |-- src/test/
|   |   `-- pom.xml
|   `-- docker-compose.yml
`-- README.md
```

### Endpoints

| Serviço | Método | Endpoint |
|---|---|---|
| Warehouse | GET | http://localhost:8081/products |
| Storefront | GET | http://localhost:8082/catalog |

### Execução local

Pré-requisitos: Java 17 e Maven.

Na raiz do repositório, abra dois terminais PowerShell.

Terminal 1:

```powershell
mvn -f ./spring-microsservices-desafio/warehouse/pom.xml spring-boot:run
```

Terminal 2:

```powershell
mvn -f ./spring-microsservices-desafio/storefront/pom.xml spring-boot:run
```

Consultas manuais:

```powershell
Invoke-RestMethod http://localhost:8081/products
Invoke-RestMethod http://localhost:8082/catalog
```

O arquivo Docker Compose original disponibiliza RabbitMQ
para experimentação local. Revise portas, credenciais e
conflitos com outros containers antes de utilizá-lo.

### Testes automatizados

Na raiz do repositório:

```powershell
mvn -f ./spring-microsservices-desafio/warehouse/pom.xml clean test
mvn -f ./spring-microsservices-desafio/storefront/pom.xml clean test
```

| Suíte | Testes aprovados |
|---|---:|
| Warehouse | 2 |
| Storefront | 2 |
| Total | 4 |

Validação realizada em containers isolados com Java 17 e Maven.

### Limitações

- Os testes são isolados e não comprovam integração ponta a ponta.
- RabbitMQ e persistência real não foram validados.
- Existe um aviso de tipos genéricos não verificados no Storefront.
- A versão do Spring Boot foi preservada durante a auditoria.
- Projeto educacional, sem certificação de produção.

## English

### Overview

An educational microservices project based on a DIO challenge,
using Java 17 and Spring Boot.

Warehouse exposes a product endpoint, while Storefront
retrieves product information through synchronous HTTP.

### Technology

Spring Boot 3.2.5, Spring Web, Maven and automated controller
tests. H2, Spring Data JPA and Spring AMQP are declared
dependencies. Docker Compose provides experimental
RabbitMQ infrastructure.

### Running and testing

Use the Maven commands and endpoint examples in the Portuguese
section.

Automated validation: four tests passed, two for each service.

### Limitations

Tests are isolated and do not demonstrate end-to-end integration.
Asynchronous messaging and complete persistence workflows
were not validated.

The project is intended for learning, not production deployment.

### Credits

Original educational context: DIO microservices challenge.

Ricardo Santos - [GitHub](https://github.com/Wricardo81)

# 🚚 Delivery Service — Smart Logistics

Microsserviço de gerenciamento de entregas desenvolvido com **Java 21 e Quarkus**, aplicando conceitos de arquitetura hexagonal, comunicação assíncrona, resiliência, idempotência e observabilidade.

## 🎯 Objetivo

Demonstrar a implementação de um microsserviço utilizando tecnologias e padrões arquiteturais empregados em sistemas corporativos, com foco em desempenho, confiabilidade, baixo acoplamento e facilidade de manutenção.

## 🛠️ Stack tecnológica

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Quarkus | Framework backend |
| Apache Kafka | Comunicação assíncrona |
| PostgreSQL | Persistência relacional |
| MongoDB | Histórico de eventos |
| Redis | Cache distribuído |
| Hibernate ORM com Panache | Persistência de dados |
| Flyway | Versionamento do banco de dados |
| NGINX | Gateway e Rate Limiting |
| Prometheus | Coleta de métricas |
| Grafana | Infraestrutura de monitoramento |
| SmallRye Fault Tolerance | Resiliência |
| OpenAPI / Swagger | Documentação REST |
| JUnit / Mockito / RestAssured | Testes automatizados |
| Docker Compose | Infraestrutura local |
| Maven | Gerenciamento de dependências |

## 🏗️ Arquitetura

O projeto utiliza Arquitetura Hexagonal (Ports and Adapters), mantendo as regras de negócio independentes dos mecanismos de infraestrutura.

```text
Cliente HTTP
     |
NGINX API Gateway
     |
Delivery Service — Quarkus
     |
     +-- REST API / Swagger
     +-- Application Services
     +-- Domain / Ports
     +-- PostgreSQL
     +-- Redis
     +-- MongoDB
     +-- Kafka Producer / Consumer
     +-- ViaCEP REST Client
     |
Prometheus / Grafana
```

### Organização dos pacotes

```text
edu.fulldev.delivery
├── domain
│   ├── model
│   ├── event
│   └── port
│       ├── in
│       └── out
├── application
│   └── service
└── infrastructure
    ├── rest
    ├── persistence
    ├── messaging
    ├── cache
    ├── document
    └── client
```

## ⚙️ Funcionalidades

- Cadastro, consulta, atualização e exclusão de entregas.
- Gerenciamento de status das entregas.
- Validação de dados de entrada.
- Tratamento de exceções.
- Publicação e consumo de eventos Kafka.
- Controle de duplicidade no processamento de eventos.
- Histórico de eventos no MongoDB.
- Cache distribuído com Redis.
- Consulta de endereços através da API ViaCEP.
- Documentação interativa com Swagger.

## 🛡️ Resiliência e confiabilidade

O projeto implementa os seguintes mecanismos:

- Retry.
- Exponential Backoff.
- Circuit Breaker.
- Timeout.
- Fallback.
- Idempotência.
- Dead Letter Topic (DLT).
- Controle de offsets Kafka.
- Cache-Aside.
- Rate Limiting.
- Invalidação de cache após confirmação da transação.

Em caso de indisponibilidade do Redis, a aplicação mantém a consulta de entregas através do PostgreSQL.

## 📨 Comunicação assíncrona

O Apache Kafka é utilizado para publicação e processamento de eventos relacionados à criação de entregas.

| Tópico | Responsabilidade |
|---|---|
| `delivery.created` | Eventos de criação de entregas |
| `delivery.created.DLT` | Eventos que excederam as tentativas de processamento |

O controle de idempotência utiliza uma tabela de eventos processados no PostgreSQL, evitando o processamento duplicado de mensagens.

## 🌐 Comunicação síncrona

A integração com a API ViaCEP utiliza Quarkus REST Client, com mecanismos de Retry, Timeout, Circuit Breaker e Fallback.

## 📡 Endpoints REST

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/deliveries` | Criar entrega |
| GET | `/api/deliveries` | Listar entregas |
| GET | `/api/deliveries/{id}` | Consultar entrega |
| PATCH | `/api/deliveries/{id}/status` | Atualizar status |
| DELETE | `/api/deliveries/{id}` | Excluir entrega |
| GET | `/api/addresses/{cep}` | Consultar endereço |

### Exemplo de requisição

```json
{
  "customerName": "Eduardo Cesar",
  "origin": "São José dos Campos - SP",
  "destination": "São Paulo - SP"
}
```

### Status disponíveis

- `PENDING`
- `IN_TRANSIT`
- `DELIVERED`
- `CANCELLED`

## 🧪 Testes automatizados

O projeto possui 19 testes automatizados executados com sucesso.

| Classe | Testes |
|---|---:|
| DeliveryTest | 4 |
| DeliveryServiceTest | 5 |
| DeliveryEventServiceTest | 3 |
| DeliveryResourceTest | 4 |
| ViaCepServiceTest | 3 |
| **Total** | **19** |

```text
Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Os testes contemplam regras de domínio, serviços, idempotência, cache, endpoints REST, Retry e Fallback.

## 📊 Observabilidade

A aplicação disponibiliza métricas e verificações de saúde através do SmallRye Health e Micrometer.

- Health Check.
- Liveness Probe.
- Readiness Probe.
- Métricas HTTP e JVM.
- Métricas de Fault Tolerance.
- Coleta de métricas com Prometheus.
- Infraestrutura Grafana disponível para criação de dashboards.

## 🐳 Infraestrutura Docker

| Serviço | Porta |
|---|---:|
| Delivery Service | 8120 |
| PostgreSQL | 5440 |
| Apache Kafka | 9096 |
| Redis | 6380 |
| MongoDB | 27018 |
| NGINX Gateway | 8180 |
| Prometheus | 9097 |
| Grafana | 3001 |

## 🚀 Executando o projeto

### Pré-requisitos

- JDK 21
- Docker
- Docker Compose
- Git

### Clonar o repositório

```bash
git clone https://github.com/edufulldev/delivery-service.git
cd delivery-service
```

### Configurar variáveis de ambiente

```bash
cp .env.example .env
```

Configure as credenciais locais no arquivo `.env`.

### Inicializar a infraestrutura

```bash
docker compose up -d
```

### Criar os tópicos Kafka

```bash
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --create --if-not-exists \
  --topic delivery.created \
  --partitions 3 \
  --replication-factor 1
```

```bash
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --create --if-not-exists \
  --topic delivery.created.DLT \
  --partitions 3 \
  --replication-factor 1
```

### Executar a aplicação

```bash
./mvnw quarkus:dev
```

### Executar os testes

Com a infraestrutura Docker inicializada:

```bash
./mvnw clean test
```

### Gerar o build

```bash
./mvnw clean package
```

## 🔗 URLs de acesso

| Recurso | URL |
|---|---|
| Swagger | http://localhost:8120/q/swagger-ui |
| OpenAPI | http://localhost:8120/q/openapi |
| Health Check | http://localhost:8120/q/health |
| Liveness | http://localhost:8120/q/health/live |
| Readiness | http://localhost:8120/q/health/ready |
| Métricas | http://localhost:8120/q/metrics |
| API Gateway | http://localhost:8180/api/deliveries |
| Prometheus | http://localhost:9097 |
| Grafana | http://localhost:3001 |

## 📐 Princípios de engenharia

- SOLID.
- Clean Code.
- Hexagonal Architecture.
- Ports and Adapters.
- Dependency Inversion.
- Event-Driven Architecture.
- Separation of Concerns.
- Resilience Patterns.
- Repository Pattern.

## 🔮 Evoluções futuras

- Integração com Amazon Aurora PostgreSQL.
- Amazon API Gateway.
- Deploy em ambiente AWS.
- Kubernetes.
- Transactional Outbox.
- Testes de carga e escalabilidade.
- Dashboards personalizados no Grafana.
- Ampliação da cobertura de testes de resiliência.

O ambiente atual utiliza PostgreSQL e NGINX locais como alternativas de desenvolvimento às respectivas soluções AWS.

## 👨‍💻 Autor

**Eduardo César**

Engenheiro de Software Sênior | Java | Spring Boot | Quarkus | Microsserviços | Angular

- [GitHub](https://github.com/edufulldev)
- [LinkedIn](https://www.linkedin.com/in/eduardocesarfulldev/)
  
Projeto desenvolvido para demonstração prática de engenharia de software, arquitetura de microsserviços, integração de sistemas e resiliência.

# Enterprise Retail Returns & Inventory Management Platform

## Overview
An enterprise, multi-tenant SaaS platform for managing retail returns, inventory, inspections and warehouse operations. It combines a Java 21/Spring Boot REST backend with a React/TypeScript Material UI frontend.

## Business problem and solution
Retail organizations need controlled, auditable handling of returned merchandise while preventing cross-tenant data access and negative inventory. This project provides tenant-scoped APIs, a return lifecycle, inspection evidence storage, disposition recommendations and real inventory/dashboard metrics.

## Main features
- Tenant and role-oriented SaaS boundaries
- JWT login and tenant-aware request context
- Product CRUD and inventory adjustments
- Stock add, remove and adjustment operations
- Returns creation and state-transition workflow
- MongoDB-backed inspection records
- Rule-based disposition recommendations
- Dashboard metrics and CSV reports
- Warehouse and tenant views
- Centralized validation and exception handling

## Technology stack
- Backend: Java 21, Spring Boot 3, Spring Security, Spring Data JPA/MongoDB/Redis, Flyway
- Frontend: React 18, TypeScript, Material UI, TanStack Query, Axios, Recharts
- Databases: PostgreSQL, MongoDB, Redis
- Infrastructure: Docker Compose, Docker, Kubernetes, GitHub Actions

## System architecture
```mermaid
flowchart LR
  Browser[React UI] --> Nginx[Nginx / API proxy]
  Nginx --> API[Spring Boot REST API]
  API --> PG[(PostgreSQL)]
  API --> Mongo[(MongoDB)]
  API --> Redis[(Redis)]
  API --> Ctl[Controllers]
  Ctl --> Svc[Service Interfaces]
  Svc --> Impl[Service Implementations]
  Impl --> Repo[Spring Data Repositories]
```

## Backend structure
```text
backend/src/main/java/com/enterprise/retail/
  controller/       HTTP request/response adapters
  service/          business interfaces
  service/impl/     business implementations
  dto/request/     validated API input
  dto/response/    API output
  domain/           JPA and MongoDB entities
  repository/       Spring Data repositories
  security/         JWT and Spring Security
  common/           tenant context and exception handling
  config/           seed and application configuration
backend/src/main/resources/
  application.yml
  db/migration/
```

## Frontend structure
```text
frontend/src/
  components/  shared layout components
  pages/       login, dashboard, products, inventory and returns
  services/    Axios API configuration
  App.tsx      protected routing
  main.tsx     application providers
```

## Database architecture
PostgreSQL entities include tenants, products, inventory and return requests. Inventory uses a version field for optimistic concurrency. MongoDB stores flexible `inspection_records` documents. Redis is configured for cache support.

Principal relationships:
- Tenant 1:N products
- Warehouse 1:N inventory
- Product 1:N inventory
- Tenant 1:N return requests
- Return 1:N inspections

## REST API documentation
All tenant-scoped endpoints require `X-Tenant-ID: NORTH` or `X-Tenant-ID: WEST`.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/auth/login` | Login and obtain JWT |
| POST | `/api/v1/auth/register` | Register/login demo account |
| GET | `/api/v1/tenants` | List tenants |
| POST | `/api/v1/tenants` | Create tenant |
| GET | `/api/v1/products` | Search/paginate products |
| GET | `/api/v1/products/{id}` | Get product |
| POST | `/api/v1/products` | Create product |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |
| GET | `/api/v1/inventory` | List inventory |
| POST | `/api/v1/inventory/stock/add` | Add stock |
| POST | `/api/v1/inventory/stock/remove` | Remove stock |
| POST | `/api/v1/inventory/adjust` | Adjust stock |
| GET | `/api/v1/returns` | Paginate returns |
| GET | `/api/v1/returns/{id}` | Get return |
| POST | `/api/v1/returns` | Initiate return |
| POST | `/api/v1/returns/{id}/transition` | Transition return status |
| GET | `/api/v1/inspections` | List inspections |
| POST | `/api/v1/inspections` | Create inspection |
| POST | `/api/v1/dispositions/recommend` | Recommend disposition |
| GET | `/api/v1/warehouses` | List warehouses |
| GET | `/api/v1/dashboard/metrics` | Real dashboard metrics |
| GET | `/api/v1/reports?period=monthly` | Report summary |
| GET | `/api/v1/reports/export` | Download CSV report |

Swagger UI is available at `/swagger-ui/index.html` when the backend is running.

## Authentication and authorization
The demo auth service issues JWTs with tenant claims. Tenant-scoped data is read through `X-Tenant-ID`. Spring Security permits auth, Swagger and health endpoints; add role authorities and JWT filtering before production use.

## Business workflows
`INITIATED -> AUTHORIZED -> RECEIVED -> IDENTIFIED -> INSPECTED -> SORTED -> DISPOSITIONED -> CLOSED`

Invalid transitions are rejected by `ReturnServiceImpl`. Inventory adjustments are transactional and reject negative available quantities.

## Environment variables
| Variable | Default |
|---|---|
| `DATABASE_URL` | H2 PostgreSQL-compatible memory database |
| `DATABASE_USERNAME` | `sa` |
| `DATABASE_PASSWORD` | empty |
| `MONGODB_URI` | `mongodb://localhost:27017/retail_inspection` |
| `REDIS_HOST` | `localhost` |
| `REDIS_PORT` | `6379` |
| `JWT_SECRET` | development key only |
| `JWT_EXPIRATION` | `3600000` |
| `FLYWAY_ENABLED` | `false` |
| `CACHE_TYPE` | `none` |

Use an environment-specific secret in every deployed environment.

## Prerequisites
- Java 21 and Maven
- Node.js 20 and npm
- Docker and Docker Compose for the containerized setup
- Optional PostgreSQL, MongoDB and Redis installations

## Backend startup
```bash
cd retail-returns-platform/backend
mvn test
mvn spring-boot:run
```
Backend: `http://localhost:8080`

## Frontend startup
```bash
cd retail-returns-platform/frontend
npm install
npm run dev
npm test
npm run build
```
Frontend: `http://localhost:5173`

## Docker setup
```bash
cd retail-returns-platform
docker compose up --build
```

## Testing
Backend tests use JUnit 5, Mockito, Spring Boot Test and MockMvc:
```bash
cd retail-returns-platform/backend
mvn test
```
Frontend tests use Vitest and React Testing Library:
```bash
cd retail-returns-platform/frontend
npm test
```

## Screenshots
No application screenshots are currently included.

## Future improvements
- Implement persistent users, roles and permissions
- Add JWT request authentication and method-level authorization
- Add complete warehouse entities and transfer workflows
- Add stock movement/audit records
- Add real image evidence upload
- Add Redis cache annotations and invalidation
- Add end-to-end Playwright tests
- Add Azure and Snowflake credentials and verified deployments

# Architecture

The application uses a modular Spring Boot service package and PostgreSQL for transactional data.
Tenant isolation is enforced with `X-Tenant-ID` and every tenant repository query includes the tenant identifier.
MongoDB stores flexible inspection evidence. Redis caches frequently read dashboard and inventory data.
The React application uses TanStack Query for server state and Material UI for enterprise screens.
Kubernetes deployments isolate workloads and use health probes and horizontal pod autoscaling.

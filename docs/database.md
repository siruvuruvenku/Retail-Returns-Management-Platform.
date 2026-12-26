# Database documentation

## PostgreSQL tables
The Flyway migration creates `tenants`, `products`, `inventory` and `return_requests`.

Key constraints:
- Tenant and SKU uniqueness
- Tenant, warehouse and product inventory uniqueness
- Unique return references
- Indexed tenant/status, tenant/SKU and tenant/inventory lookups

JPA runtime can create H2-compatible tables for local development when Flyway is disabled.

## MongoDB
`inspection_records` stores tenant ID, return ID, inspector, condition, defects, evidence URLs and notes.

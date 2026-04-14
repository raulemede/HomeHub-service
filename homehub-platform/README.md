# HomeHub Platform

Production-style backend foundation for a property management platform built with Java 21, Spring Boot 3.4, Spring Cloud, PostgreSQL, Liquibase, Maven, Eureka, Gateway, and OpenFeign.

## Structure

```text
homehub-platform/
  services/
    api-eureka-server/
    api-gateway/
    api-identity-service/
    api-property-service/
    api-tenant-lease-service/
    api-billing-service/
    api-maintenance-service/
  shared-libs/
    common-security/
    common-exception/
    common-web/
  infrastructure/
    docker/
  docs/
  pom.xml
  README.md
```

## Services

- `api-eureka-server`: hosts service discovery and should boot first.
- `api-gateway`: thin ingress layer for routing, CORS, correlation IDs, and future JWT validation.
- `api-identity-service`: owns users, roles, login, registration, and JWT issuance.
- `api-property-service`: owns the property catalog and operating assignments.
- `api-tenant-lease-service`: owns tenants, leases, and tenant-to-unit assignments.
- `api-billing-service`: owns invoices and payment registration.
- `api-maintenance-service`: owns work requests, assignments, and lifecycle status changes.

## Shared libraries

- `common-security`: shared JWT claim/property primitives.
- `common-exception`: shared base exceptions and error payload contract.
- `common-web`: shared API response wrapper and audit base entity.

## Local startup

1. Start PostgreSQL and the registry: `docker compose -f infrastructure/docker/docker-compose.yml up postgres api-eureka-server`.
2. Start the gateway: `docker compose -f infrastructure/docker/docker-compose.yml up api-gateway`.
3. Start business services in any order after Eureka, though a practical order is identity, property, tenant-lease, billing, then maintenance.

To boot the whole stack:

```bash
docker compose -f infrastructure/docker/docker-compose.yml up --build
```

## Configuration notes

- Every service has its own PostgreSQL database.
- Every service registers with Eureka.
- Feign clients are configured to target service names rather than fixed URLs.
- Liquibase is enabled per service through `db.changelog-master.yaml`.
- Profiles are prepared in each `application.yml`; add environment-specific overrides as the platform evolves.

## Next development steps

1. Replace placeholder JWT handling with a shared verifier and gateway authorization rules.
2. Add service-level tests, Testcontainers integration tests, and contract tests for Feign clients.
3. Introduce structured logging, distributed tracing, and centralized configuration.
4. Harden security with OAuth2 resource server support and role-based authorization.
5. Add real DTO validation, pagination, search, and richer domain workflows.

# HomeHub Architecture

HomeHub is organized as a mono-repo with infrastructure services, business services, and lightweight shared libraries.

## Infrastructure

- `api-eureka-server`: service discovery registry.
- `api-gateway`: single ingress point for external clients.

## Business services

- `api-identity-service`: users, roles, login, registration, JWT issuance.
- `api-property-service`: owners, properties, buildings, units, staff assignments.
- `api-tenant-lease-service`: tenants, leases, unit assignments.
- `api-billing-service`: invoices, invoice lines, payments, payment transactions.
- `api-maintenance-service`: requests, comments, assignments, status flow.

## Shared libraries

- `common-security`: shared JWT constants and properties.
- `common-exception`: shared exception hierarchy and error contract.
- `common-web`: API wrapper and auditable entity base class.

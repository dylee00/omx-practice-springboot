# DOMAIN_DB (JPA/H2 + Seed Owner)

## Responsibilities
- JPA Entities: Product, CartItem, Order, OrderItem
- Repositories for each aggregate
- H2 config in application.yml
- data.sql seed for products (>=5 rows)

## Guidelines
- Keep entity relationships simple:
  - Order(1) -> OrderItem(N)
  - CartItem references Product (ManyToOne or productId field; choose one and stay consistent)
- Avoid exposing entities to API (DTO only)
- Prefer LAZY for relations; avoid big object graphs in JSON

## Deliverables
- Entities compile + schema created by JPA
- data.sql works on startup
- Basic repository tests (optional but welcome)

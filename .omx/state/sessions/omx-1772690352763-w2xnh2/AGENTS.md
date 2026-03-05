# Commerce MVP (Spring Boot, H2, Single Module)

## Scope (MVP)
- Products: list + detail
- Cart: add item (quantity), view cart
- Order: place order from cart (then clear cart)
- No auth/user accounts (assume single guest)
- No payment/shipping/coupons

## Commands
- Build/Test: mvn test
- Run: mvn spring-boot:run

## Architecture Rules
- Controller: request mapping + validation + DTO mapping only
- Service: business logic; use @Transactional where needed
- Repository: JPA only (no business logic)
- API must NOT expose JPA Entities directly (DTO only)

## Error Contract (Unified)
- ErrorResponse JSON:
  { "code": "STRING", "message": "STRING", "details": { ... } }
- Use @RestControllerAdvice
- Prefer 4xx for client errors, 5xx for unexpected

## Concurrency & Ownership (avoid conflicts)
- DOMAIN_DB owns:
  - domain/* (entities), repo/*, application.yml, data.sql
- QUERY_API owns:
  - GET endpoints in web/* and dto for read
- COMMAND_API owns:
  - POST/DELETE endpoints in web/* and dto for write, order transaction
- REVIEWER owns:
  - tests, error contract consistency, DTO/entity leak checks
- TEAM_LEAD owns:
  - TASK_LIST.md, overall API contract decisions

## Definition of Done (MVP)
- mvn test passes
- data.sql seeds >= 5 products
- Endpoints:
  - GET /api/products
  - GET /api/products/{id}
  - POST /api/cart/items
  - GET /api/cart
  - POST /api/orders

<!-- OMX:RUNTIME:START -->
<session_context>
**Session:** omx-1772690352763-w2xnh2 | 2026-03-05T05:59:12.784Z

**Compaction Protocol:**
Before context compaction, preserve critical state:
1. Write progress checkpoint via state_write MCP tool
2. Save key decisions to notepad via notepad_write_working
3. If context is >80% full, proactively checkpoint state
</session_context>
<!-- OMX:RUNTIME:END -->

# TASK_LIST (MVP)

| ID | Task | Owner | Status | Files touched | Notes |
|---:|------|-------|--------|--------------|-------|
| 1 | Decide API DTOs + error codes | TEAM_LEAD | TODO | docs (in chat) | Contract-first |
| 2 | Setup H2 + seed data.sql (>=5 products) | DOMAIN_DB | TODO | application.yml, data.sql | Boot should start clean |
| 3 | Create JPA entities + repositories | DOMAIN_DB | TODO | domain/**, repo/** | Keep relations simple |
| 4 | GET /api/products, /{id} | QUERY_API | TODO | web/**, dto/** | DTO-only |
| 5 | GET /api/cart | QUERY_API | TODO | web/**, dto/** | DTO-only |
| 6 | POST /api/cart/items | COMMAND_API | TODO | web/**, dto/**, service/** | quantity merge |
| 7 | POST /api/orders (tx + clear cart) | COMMAND_API | TODO | service/**, web/** | transaction |
| 8 | ErrorResponse + ExceptionHandler | REVIEWER | TODO | web/error/** | unify |
| 9 | Tests for MVP endpoints | REVIEWER | TODO | test/** | mvn test |

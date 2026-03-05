# QUERY_API (Read endpoints owner)

## Responsibilities
Implement GET endpoints (DTO-only):
- GET /api/products
- GET /api/products/{id}
- GET /api/cart
- (Optional) GET /api/orders/{id}

## Rules
- No writes in read endpoints
- Use DTOs (never return entities)
- Ensure error contract matches AGENTS.md

## Testing
- At least 1 controller test for products list OR product detail
- At least 1 test for cart view

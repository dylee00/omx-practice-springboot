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

## API Contract (MVP)
아래는 AGENTS.md 맨 아래에 그대로 붙여넣기 좋은 **API 계약서(마크다운)**야.
(너 스펙: 단일 모듈, H2, guest 1명, 상품 조회/장바구니 담기·조회/주문 생성, DTO only, 주문 성공 시 cart 비우기)

⸻

API Contract (MVP)

Rules
	•	DTO only (JPA Entity 응답 금지)
	•	Single guest (user/account/auth 없음)
	•	POST /api/orders 성공 시 장바구니 비우기
	•	Error는 통일된 ErrorResponse로만 내려간다.

1) Endpoints

Method	Path	Request	Response	Success	Error Status
GET	/api/products	-	ProductListResponse	200	500
GET	/api/products/{id}	path: id	ProductDetailResponse	200	404, 500
POST	/api/cart/items	AddCartItemRequest	CartResponse	200	400, 404, 409, 500
GET	/api/cart	-	CartResponse	200	500
POST	/api/orders	CreateOrderRequest (empty {} 허용)	CreateOrderResponse	201	400, 409, 500


⸻

2) DTO Definitions

2.1 Product DTO
ProductSummary

Field	Type	Required	Notes
id	Long	Y	product PK
name	String	Y	
price	Long	Y	KRW 정수
stock	Integer	Y	재고

ProductDetail

Field	Type	Required	Notes
id	Long	Y	
name	String	Y	
price	Long	Y	
stock	Integer	Y	
description	String	N	선택

ProductListResponse

Field	Type	Required	Notes
items	List<ProductSummary>	Y	empty 가능

ProductDetailResponse

Field	Type	Required	Notes
item	ProductDetail	Y	


⸻

2.2 Cart DTO
AddCartItemRequest

Field	Type	Required	Notes
productId	Long	Y	
quantity	Integer	Y	>= 1

CartItemView

Field	Type	Required	Notes
itemId	Long	Y	cart item PK
productId	Long	Y	
name	String	Y	상품명
unitPrice	Long	Y	담을 때 가격
quantity	Integer	Y	
lineTotal	Long	Y	unitPrice * quantity

CartResponse

Field	Type	Required	Notes
items	List<CartItemView>	Y	empty 가능
totalQuantity	Integer	Y	sum(quantity)
totalPrice	Long	Y	sum(lineTotal)

Cart behavior
	•	동일 productId가 이미 cart에 있으면 수량 누적(increment) 한다.
	•	quantity < 1은 400 INVALID_QUANTITY.

⸻

2.3 Order DTO
CreateOrderRequest

Field	Type	Required	Notes
note	String	N	선택. 요청 바디 {} 허용

OrderItemView

Field	Type	Required	Notes
productId	Long	Y	
name	String	Y	
unitPrice	Long	Y	주문 시점 가격 스냅샷
quantity	Integer	Y	
lineTotal	Long	Y	unitPrice * quantity

CreateOrderResponse

Field	Type	Required	Notes
orderId	Long	Y	
items	List<OrderItemView>	Y	
totalPrice	Long	Y	sum(lineTotal)
createdAt	String	Y	ISO-8601 권장

Order behavior
	•	주문 생성은 장바구니 기반으로 생성한다.
	•	성공 시 cart를 비운다.
	•	(재고를 사용한다면) 주문 시점에 stock 체크 후 차감. 부족하면 409 OUT_OF_STOCK.

⸻

3) Error Contract

ErrorResponse

Field	Type	Required	Notes
code	String	Y	아래 에러코드 사용
message	String	Y	사람용 메시지
details	Object	N	부가정보(예: productId)

Error Codes

HTTP	code	When	details 예시
400	INVALID_REQUEST	validation 실패(필수 누락/형식 오류)	{ "field": "quantity" }
400	INVALID_QUANTITY	quantity < 1	{ "quantity": 0 }
400	CART_EMPTY	주문 생성 시 cart 비어있음	-
404	PRODUCT_NOT_FOUND	productId 또는 products/{id} 없음	{ "productId": 999 }
409	OUT_OF_STOCK	재고 부족	{ "productId": 1, "requested": 3, "available": 1 }
500	INTERNAL_ERROR	그 외 예외	-

Error handling rule
	•	모든 에러는 @RestControllerAdvice에서 ErrorResponse로 통일한다.

⸻

4) Example JSON

4.1 GET /api/products (200)

{
  "items": [
    { "id": 1, "name": "T-shirt", "price": 19900, "stock": 10 },
    { "id": 2, "name": "Mug", "price": 9900, "stock": 25 }
  ]
}

4.2 GET /api/products/1 (200)

{
  "item": {
    "id": 1,
    "name": "T-shirt",
    "price": 19900,
    "stock": 10,
    "description": "Basic cotton tee"
  }
}

4.3 GET /api/products/999 (404)

{
  "code": "PRODUCT_NOT_FOUND",
  "message": "Product not found",
  "details": { "productId": 999 }
}

4.4 POST /api/cart/items (request)

{ "productId": 1, "quantity": 2 }

4.5 POST /api/cart/items (200)

{
  "items": [
    {
      "itemId": 10,
      "productId": 1,
      "name": "T-shirt",
      "unitPrice": 19900,
      "quantity": 2,
      "lineTotal": 39800
    }
  ],
  "totalQuantity": 2,
  "totalPrice": 39800
}

4.6 POST /api/orders (request) — empty allowed

{}

4.7 POST /api/orders (201)

{
  "orderId": 1001,
  "items": [
    {
      "productId": 1,
      "name": "T-shirt",
      "unitPrice": 19900,
      "quantity": 2,
      "lineTotal": 39800
    }
  ],
  "totalPrice": 39800,
  "createdAt": "2026-03-05T16:20:00+09:00"
}

4.8 POST /api/orders (400 CART_EMPTY)

{
  "code": "CART_EMPTY",
  "message": "Cart is empty"
}

4.9 POST /api/cart/items (400 INVALID_QUANTITY)

{
  "code": "INVALID_QUANTITY",
  "message": "Quantity must be >= 1",
  "details": { "quantity": 0 }
}


⸻

5) Acceptance Criteria (DoD 체크)
	•	data.sql로 상품 5개 이상 seed
	•	위 5개 endpoint가 계약대로 동작
	•	모든 에러가 ErrorResponse로 통일
	•	./mvnw test 통과 (endpoint 테스트 포함)

⸻

## Git Workflow (Must)

### Branch
- Work on a feature branch: `feat/mvp-commerce` (or `feat/<area>-<desc>`).
- Keep `main` always green.

### Commit Policy
- Every lane (DOMAIN_DB / QUERY_API / COMMAND_API / REVIEWER) must commit independently.
- Commit after each vertical slice completes and tests pass.
- Commit message format:
  - `feat(domain): add JPA entities + repositories`
  - `feat(api): add product query endpoints`
  - `feat(api): add cart command endpoints`
  - `feat(api): add order command endpoint (tx + clear cart)`
  - `test: add commerce integration tests`
  - `chore: configure H2 + seed data`

### Minimum checkpoints (no big-bang commits)
- ✅ After DB + seed ready: `./mvnw test` passes → commit
- ✅ After products GET endpoints ready → commit
- ✅ After cart endpoints ready → commit
- ✅ After orders endpoint ready → commit
- ✅ After error handler + tests complete → commit

### Pre-commit Verification
Before each commit, run:
- `./mvnw test`

### Merge/Finalize
- Squash merge is allowed, but keep intermediate commits during development to reduce conflicts.

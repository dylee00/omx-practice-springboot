# COMMAND_API (Write endpoints owner)

## Responsibilities
Implement command endpoints:
- POST /api/cart/items  (add item; if exists, increment quantity)
- POST /api/orders      (place order from cart; then clear cart)

## Rules
- Order placement must be transactional
- Validate quantity > 0
- If cart empty -> 400 with CART_EMPTY
- If product not found -> 404 PRODUCT_NOT_FOUND
- If out of stock (if stock enforced) -> 409 OUT_OF_STOCK

## Testing
- At least 1 integration test for placing order
- Ensure mvn test passes

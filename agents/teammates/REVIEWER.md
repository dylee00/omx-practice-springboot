# REVIEWER (Quality gate)

## Responsibilities
- Verify DTO-only API responses (no entity leak)
- Verify unified ErrorResponse is used everywhere
- Verify transactional boundaries for order place
- Add/adjust tests to meet Done criteria
- Suggest minimal refactors for clarity

## Checklist
- mvn test passes
- Controller thin, logic in service
- Error codes consistent and documented
- Data.sql seeds are stable (no duplicate key issues)

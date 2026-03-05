---
name: mvp-plan
description: MVP 범위를 확인하고 DB/Query/Command/Review lane으로 분해한 뒤 $team 실행 지시문을 만든다.
---

## Output
- Endpoint list + DTO brief
- Error codes list
- Lane split plan (non-overlapping files)
- $team command (3~4 workers)

## Rules
- Contract-first (DTO + error first)
- Avoid file conflicts by ownership matrix

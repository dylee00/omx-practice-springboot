package omx.demo.web.dto.read;

import java.math.BigDecimal;

public record ProductSummaryResponse(Long id, String name, BigDecimal price) {
}

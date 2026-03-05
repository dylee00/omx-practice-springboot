package omx.demo.web.dto.read;

import java.math.BigDecimal;

public record ProductDetailResponse(Long id, String name, String description, BigDecimal price) {
}

package omx.demo.web.dto.read;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long orderId,
        LocalDateTime orderedAt,
        List<OrderItemResponse> items,
        int totalQuantity,
        BigDecimal totalAmount
) {
}

package omx.demo.web;

import omx.demo.domain.CustomerOrder;
import omx.demo.domain.OrderItem;
import omx.demo.service.OrderService;
import omx.demo.web.dto.read.OrderItemResponse;
import omx.demo.web.dto.read.OrderResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderCommandController {

    private final OrderService orderService;

    public OrderCommandController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponse placeOrder() {
        CustomerOrder order = orderService.placeOrder();
        List<OrderItemResponse> items = order.getItems().stream()
                .map(this::toOrderItemResponse)
                .toList();

        int totalQuantity = items.stream().mapToInt(OrderItemResponse::quantity).sum();
        BigDecimal totalAmount = items.stream()
                .map(OrderItemResponse::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new OrderResponse(order.getId(), order.getOrderedAt(), items, totalQuantity, totalAmount);
    }

    private OrderItemResponse toOrderItemResponse(OrderItem item) {
        BigDecimal lineTotal = item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
        return new OrderItemResponse(item.getProductId(), item.getProductName(), item.getUnitPrice(), item.getQuantity(), lineTotal);
    }
}

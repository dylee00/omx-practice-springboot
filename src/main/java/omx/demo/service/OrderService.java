package omx.demo.service;

import omx.demo.domain.CartItem;
import omx.demo.domain.CustomerOrder;
import omx.demo.domain.OrderItem;
import omx.demo.repo.CartItemRepository;
import omx.demo.repo.CustomerOrderRepository;
import omx.demo.web.error.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final CustomerOrderRepository customerOrderRepository;
    private final CartItemRepository cartItemRepository;

    public OrderService(CustomerOrderRepository customerOrderRepository, CartItemRepository cartItemRepository) {
        this.customerOrderRepository = customerOrderRepository;
        this.cartItemRepository = cartItemRepository;
    }

    @Transactional
    public CustomerOrder placeOrder() {
        List<CartItem> cartItems = cartItemRepository.findAllByOrderByIdAsc();
        if (cartItems.isEmpty()) {
            throw new BadRequestException("CART_EMPTY", "Cart is empty", Map.of());
        }

        CustomerOrder order = new CustomerOrder(LocalDateTime.now());
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem(
                    order,
                    cartItem.getProduct().getId(),
                    cartItem.getProduct().getName(),
                    cartItem.getProduct().getPrice(),
                    cartItem.getQuantity()
            );
            order.addItem(orderItem);
        }

        CustomerOrder savedOrder = customerOrderRepository.save(order);
        cartItemRepository.deleteAllInBatch();
        return savedOrder;
    }
}

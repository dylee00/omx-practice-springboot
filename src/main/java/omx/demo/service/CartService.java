package omx.demo.service;

import omx.demo.domain.CartItem;
import omx.demo.domain.Product;
import omx.demo.repo.CartItemRepository;
import omx.demo.repo.ProductRepository;
import omx.demo.web.error.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public CartItem addItem(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", productId));

        CartItem cartItem = cartItemRepository.findByProductId(productId)
                .map(existing -> {
                    existing.addQuantity(quantity);
                    return existing;
                })
                .orElseGet(() -> new CartItem(product, quantity));

        return cartItemRepository.save(cartItem);
    }

    @Transactional(readOnly = true)
    public List<CartItem> getCartItems() {
        return cartItemRepository.findAllByOrderByIdAsc();
    }

    @Transactional
    public void clearCart() {
        cartItemRepository.deleteAllInBatch();
    }
}

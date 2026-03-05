package omx.demo.web;

import jakarta.validation.Valid;
import omx.demo.service.CartService;
import omx.demo.web.dto.write.AddCartItemRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartCommandController {

    private final CartService cartService;

    public CartCommandController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/items")
    public ResponseEntity<Void> addCartItem(@Valid @RequestBody AddCartItemRequest request) {
        cartService.addItem(request.productId(), request.quantity());
        return ResponseEntity.ok().build();
    }
}

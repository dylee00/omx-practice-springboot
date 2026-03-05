package omx.demo.web;

import omx.demo.domain.Product;
import omx.demo.service.ProductService;
import omx.demo.web.dto.read.ProductDetailResponse;
import omx.demo.web.dto.read.ProductSummaryResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductQueryController {

    private final ProductService productService;

    public ProductQueryController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductSummaryResponse> getProducts() {
        return productService.getProducts().stream()
                .map(this::toSummary)
                .toList();
    }

    @GetMapping("/{id}")
    public ProductDetailResponse getProduct(@PathVariable("id") Long id) {
        Product product = productService.getProduct(id);
        return new ProductDetailResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }

    private ProductSummaryResponse toSummary(Product product) {
        return new ProductSummaryResponse(product.getId(), product.getName(), product.getPrice());
    }
}

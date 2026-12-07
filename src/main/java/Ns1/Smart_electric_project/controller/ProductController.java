package Ns1.Smart_electric_project.controller;
import Ns1.Smart_electric_project.dto.DashboardResponse;
import Ns1.Smart_electric_project.entity.Product;
import Ns1.Smart_electric_project.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(originPatterns = "http://localhost:*")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product addProduct(@Valid @RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable String id,
            @Valid @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @PatchMapping("/{id}/stock")
    public Product updateStock(
            @PathVariable String id,
            @RequestBody Map<String, Integer> request) {

        Integer change = request.get("change");

        if (change == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Stock change is required");
        }

        return productService.updateStock(id, change);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam String keyword) {

        return productService.searchProducts(keyword);
    }
    @GetMapping("/category")
    public List<Product> getProductsByCategory(
            @RequestParam String name) {

        return productService.getProductsByCategory(name);
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts(
            @RequestParam(defaultValue = "5") Integer threshold) {

        return productService.getLowStockProducts(threshold);
    }
    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {
        return productService.getDashboard();
    }
}

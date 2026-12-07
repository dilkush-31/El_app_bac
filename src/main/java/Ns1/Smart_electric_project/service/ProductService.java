package Ns1.Smart_electric_project.service;

import Ns1.Smart_electric_project.dto.DashboardResponse;
import org.springframework.stereotype.Service;
import Ns1.Smart_electric_project.entity.Product;
import Ns1.Smart_electric_project.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product product) {
        product.beforeInsert();
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }
    public List<Product> searchProducts(String keyword) {

        return productRepository
                .findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword
                );
    }
    public List<Product> getProductsByCategory(String category) {

        return productRepository.findByCategoryIgnoreCase(category);
    }

    public List<Product> getLowStockProducts(Integer threshold) {

        return productRepository.findByQuantityLessThanEqual(threshold);
    }

    public Product updateProduct(String id, Product updatedProduct) {

        Product product = getProductById(id);

        product.setProductName(updatedProduct.getProductName());
        product.setBrand(updatedProduct.getBrand());
        product.setModelNumber(updatedProduct.getModelNumber());
        product.setCategory(updatedProduct.getCategory());
        product.setPrice(updatedProduct.getPrice());

        product.beforeUpdate();

        return productRepository.save(product);
    }

    public Product updateStock(String id, Integer change) {

        Product product = getProductById(id);

        int newQuantity = product.getQuantity() + change;

        if (newQuantity < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient stock");
        }

        product.setQuantity(newQuantity);
        product.beforeUpdate();

        return productRepository.save(product);
    }

    public void deleteProduct(String id) {

        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found");
        }

        productRepository.deleteById(id);
    }
    public DashboardResponse getDashboard() {

        List<Product> products = productRepository.findAll();

        long totalProducts = products.size();

        long totalQuantity = products.stream()
                .mapToLong(Product::getQuantity)
                .sum();

        long lowStockProducts = products.stream()
                .filter(product -> product.getQuantity() <= 5)
                .count();

        return new DashboardResponse(
                totalProducts,
                totalQuantity,
                lowStockProducts
        );
    }
}

package Ns1.Smart_electric_project.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.math.BigDecimal;
import Ns1.Smart_electric_project.dto.SalesSummaryResponse;
import java.math.BigDecimal;
import Ns1.Smart_electric_project.entity.Product;
import Ns1.Smart_electric_project.entity.Sale;
import Ns1.Smart_electric_project.repository.ProductRepository;
import Ns1.Smart_electric_project.repository.SaleRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;

    public SaleService(
            SaleRepository saleRepository,
            ProductRepository productRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
    }

    public Sale recordSale(String productId, Integer quantitySold) {

        if (quantitySold == null || quantitySold <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero"
            );
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));

        if (product.getQuantity() < quantitySold) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient stock"
            );
        }

        BigDecimal sellingPrice = product.getPrice();

        BigDecimal totalAmount = sellingPrice.multiply(
                BigDecimal.valueOf(quantitySold)
        );

        // Reduce product stock
        product.setQuantity(product.getQuantity() - quantitySold);
        product.beforeUpdate();
        productRepository.save(product);

        // Create sale record
        Sale sale = new Sale();
        sale.setProductId(product.getId());
        sale.setProductName(product.getProductName());
        sale.setQuantitySold(quantitySold);
        sale.setSellingPrice(sellingPrice);
        sale.setTotalAmount(totalAmount);
        sale.setSaleDate(LocalDateTime.now());

        return saleRepository.save(sale);
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAllByOrderBySaleDateDesc();
    }

    public List<Sale> getSalesByProduct(String productId) {
        return saleRepository.findByProductId(productId);
    }
    public SalesSummaryResponse getTodaySalesSummary() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        List<Sale> todaySales = saleRepository.findBySaleDateBetween(
                startOfDay,
                endOfDay
        );

        long totalSales = todaySales.size();

        BigDecimal totalRevenue = todaySales.stream()
                .map(Sale::getTotalAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long totalQuantity = todaySales.stream()
                .mapToLong(sale -> sale.getQuantitySold() == null
                        ? 0
                        : sale.getQuantitySold())
                .sum();

        return new SalesSummaryResponse(
                totalSales,
                totalRevenue,
                totalQuantity
        );
    }

}
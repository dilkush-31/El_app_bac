package Ns1.Smart_electric_project.controller;

import Ns1.Smart_electric_project.entity.Sale;
import Ns1.Smart_electric_project.service.SaleService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(originPatterns = "http://localhost:*")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    // Record a new sale
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sale recordSale(@RequestBody Map<String, Object> request) {

        String productId = (String) request.get("productId");

        Integer quantitySold = Integer.valueOf(
                request.get("quantitySold").toString()
        );

        return saleService.recordSale(productId, quantitySold);
    }

    // Get all sales
    @GetMapping
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }

    // Get sales of a particular product
    @GetMapping("/product/{productId}")
    public List<Sale> getSalesByProduct(
            @PathVariable String productId) {

        return saleService.getSalesByProduct(productId);
    }
    // Get today's sales summary
    @GetMapping("/summary/today")
    public Ns1.Smart_electric_project.dto.SalesSummaryResponse getTodaySalesSummary() {
        return saleService.getTodaySalesSummary();
    }
}
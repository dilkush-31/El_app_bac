package Ns1.Smart_electric_project.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

    @Document(collection = "products")
    public class Product {

        @Id
        private String id;

        @NotBlank(message = "Product name is required")
        private String productName;

        private String brand;
        private String modelNumber;
        private String category;

        @NotNull
        @DecimalMin("0.0")
        private BigDecimal price;

        @NotNull
        @Min(0)
        private Integer quantity = 0;

        private Instant createdAt;
        private Instant updatedAt;

        public Product() {
        }

        public void beforeInsert() {
            Instant now = Instant.now();
            createdAt = now;
            updatedAt = now;
        }

        public void beforeUpdate() {
            updatedAt = Instant.now();
        }

        public String getId() {
            return id;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getBrand() {
            return brand;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }

        public String getModelNumber() {
            return modelNumber;
        }

        public void setModelNumber(String modelNumber) {
            this.modelNumber = modelNumber;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public Instant getUpdatedAt() {
            return updatedAt;
        }
    }

package Ns1.Smart_electric_project.dto;



public class DashboardResponse {

    private long totalProducts;
    private long totalQuantity;
    private long lowStockProducts;

    public DashboardResponse(
            long totalProducts,
            long totalQuantity,
            long lowStockProducts) {

        this.totalProducts = totalProducts;
        this.totalQuantity = totalQuantity;
        this.lowStockProducts = lowStockProducts;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public long getTotalQuantity() {
        return totalQuantity;
    }

    public long getLowStockProducts() {
        return lowStockProducts;
    }
}

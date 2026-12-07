package Ns1.Smart_electric_project.dto;

import java.math.BigDecimal;

public class SalesSummaryResponse {

    private long totalSalesToday;
    private BigDecimal totalRevenueToday;
    private long totalQuantitySoldToday;

    public SalesSummaryResponse() {
    }

    public SalesSummaryResponse(
            long totalSalesToday,
            BigDecimal totalRevenueToday,
            long totalQuantitySoldToday) {

        this.totalSalesToday = totalSalesToday;
        this.totalRevenueToday = totalRevenueToday;
        this.totalQuantitySoldToday = totalQuantitySoldToday;
    }

    public long getTotalSalesToday() {
        return totalSalesToday;
    }

    public void setTotalSalesToday(long totalSalesToday) {
        this.totalSalesToday = totalSalesToday;
    }

    public BigDecimal getTotalRevenueToday() {
        return totalRevenueToday;
    }

    public void setTotalRevenueToday(BigDecimal totalRevenueToday) {
        this.totalRevenueToday = totalRevenueToday;
    }

    public long getTotalQuantitySoldToday() {
        return totalQuantitySoldToday;
    }

    public void setTotalQuantitySoldToday(long totalQuantitySoldToday) {
        this.totalQuantitySoldToday = totalQuantitySoldToday;
    }
}

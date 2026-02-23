package com.carshowroom.DK3Cars.dto;

import lombok.Data;

@Data
public class DashboardDTO {

    private Long totalCars;
    private Long totalBookings;

    private Long confirmedBookings;
    private Long rejectedBookings;
    private Long waitingBookings;

    private Double totalSales;
    private Double pendingPayments;
    private Double completedPayments;
}

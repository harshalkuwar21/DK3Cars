package com.carshowroom.DK3Cars.dto;

import lombok.Data;
import java.util.List;

@Data
public class DashboardResponseDTO {

    private long totalCars;
    private long totalBookings;
    private long confirmed;
    private long rejected;
    private long waiting;

    private double totalSales;
    private double pendingPayments;
    private double completedPayments;

    private List<?> bookings;
}
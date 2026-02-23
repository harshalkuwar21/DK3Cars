package com.carshowroom.DK3Cars.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class BookingDTO {

    private Long id;
    private String customerName;
    private String phone;
    private String carName;
    private String carImage;
    private LocalDate bookingDate;
    private String pickupLocation;
    private String dropLocation;
    private String status;
    private Double price;
    private String fuelType;
}

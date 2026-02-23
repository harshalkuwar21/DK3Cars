package com.carshowroom.DK3Cars.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    public static final String Status = null;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String phone;
    private String carName;
    private String carImage;

    private LocalDate bookingDate;
    private String pickupLocation;
    private String dropLocation;
    private Double price;
    private String fuelType;

    private String status; // Pending, Approved, Rejected

    public enum Status {
    CONFIRMED,
    REJECTED,
    WAITING
}

}

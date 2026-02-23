package com.carshowroom.DK3Cars.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    public static final String Status = null;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;
    private Long userId;

    private String customerName;
    private String email;
    private String vehicleName;

    private Double amount;

    private String paymentMethod;
    private String transactionId;
    private String utr;

    private String status; // Pending, Approved, Rejected

    private String invoiceNumber;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public String getCarName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCarName'");
    }
}

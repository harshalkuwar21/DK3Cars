package com.carshowroom.DK3Cars.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PaymentDTO {

    private Long id;
    private String customerName;
    private String carName;
    private Double amount;
    private String paymentMethod;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

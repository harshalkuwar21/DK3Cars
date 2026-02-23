package com.carshowroom.DK3Cars.mapper;

import com.carshowroom.DK3Cars.dto.PaymentDTO;
import com.carshowroom.DK3Cars.entity.Payment;

public class PaymentMapper {

    public static PaymentDTO toDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();

        dto.setId(payment.getId());
        dto.setCustomerName(payment.getCustomerName());
        dto.setCarName(payment.getCarName());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setStatus(payment.getStatus());
        dto.setCreatedAt(payment.getCreatedAt());
        dto.setUpdatedAt(payment.getUpdatedAt());

        return dto;
    }
}

package com.carshowroom.DK3Cars.service;

import com.carshowroom.DK3Cars.dto.PaymentDTO;
import com.carshowroom.DK3Cars.entity.Payment;
import com.carshowroom.DK3Cars.mapper.PaymentMapper;
import com.carshowroom.DK3Cars.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public List<PaymentDTO> getAll(String status) {
        List<Payment> payments;

        if (status != null) {
            payments = repository.findByStatus(status);
        } else {
            payments = repository.findAll();
        }

        return payments.stream()
                .map(PaymentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void approvePayment(Long id) {
        Payment payment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("Approved");
        payment.setUpdatedAt(LocalDateTime.now());
        repository.save(payment);
    }
}

package com.carshowroom.DK3Cars.controller;

import com.carshowroom.DK3Cars.dto.PaymentDTO;
import com.carshowroom.DK3Cars.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService service;

    @GetMapping
    public Map<String, Object> getPayments(
            @RequestParam(required = false) String status) {

        List<PaymentDTO> payments = service.getAll(status);

        Map<String, Object> response = new HashMap<>();
        response.put("data", payments);
        return response;
    }

    @PutMapping("/{id}/approve")
    public void approvePayment(@PathVariable Long id) {
        service.approvePayment(id);
    }
}

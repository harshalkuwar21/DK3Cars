package com.carshowroom.DK3Cars.repository;

import com.carshowroom.DK3Cars.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByStatus(String status);

    @Query("SELECT COALESCE(SUM(p.amount),0) FROM Payment p WHERE p.status = :status")
Double sumByStatus(String status);

}

package com.carshowroom.DK3Cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carshowroom.DK3Cars.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    long countByStatus(String status);

}

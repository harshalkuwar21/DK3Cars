package com.carshowroom.DK3Cars.repository;

import com.carshowroom.DK3Cars.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}

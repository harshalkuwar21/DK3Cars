package com.carshowroom.DK3Cars.mapper;

import com.carshowroom.DK3Cars.dto.VehicleDTO;
import com.carshowroom.DK3Cars.entity.Vehicle;

public class VehicleMapper {

    public static Vehicle toEntity(VehicleDTO dto) {

        if (dto == null) return null;

        return Vehicle.builder()
                .id(dto.getId())
                .name(dto.getName())
                .brand(dto.getBrand())
                .price(dto.getPrice())
                .image(dto.getImage())
                .mileage(dto.getMileage())
                .power(dto.getPower())
                .torque(dto.getTorque())
                .rating(dto.getRating() != null ? dto.getRating() : 0.0)
                .features(dto.getFeatures() != null ? dto.getFeatures() : new java.util.ArrayList<>())
                .build();
    }

    public static VehicleDTO toDTO(Vehicle vehicle) {

        if (vehicle == null) return null;

        return VehicleDTO.builder()
                .id(vehicle.getId())
                .name(vehicle.getName())
                .brand(vehicle.getBrand())
                .price(vehicle.getPrice())
                .image(vehicle.getImage())
                .mileage(vehicle.getMileage())
                .power(vehicle.getPower())
                .torque(vehicle.getTorque())
                .rating(vehicle.getRating())
                .features(vehicle.getFeatures())
                .build();
    }
}

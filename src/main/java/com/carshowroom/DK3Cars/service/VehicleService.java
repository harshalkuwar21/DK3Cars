package com.carshowroom.DK3Cars.service;

import com.carshowroom.DK3Cars.dto.VehicleDTO;
import com.carshowroom.DK3Cars.entity.Vehicle;
import com.carshowroom.DK3Cars.mapper.VehicleMapper;
import com.carshowroom.DK3Cars.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleDTO addVehicle(VehicleDTO dto) {

        Vehicle vehicle = VehicleMapper.toEntity(dto);
        Vehicle saved = vehicleRepository.save(vehicle);

        return VehicleMapper.toDTO(saved);
    }

    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(VehicleMapper::toDTO)
                .collect(Collectors.toList());
    }

    public boolean deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
        return false;
    }

    public VehicleDTO getVehicleById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVehicleById'");
    }

    public VehicleDTO updateVehicle(Long id, VehicleDTO dto) {

        throw new UnsupportedOperationException("Unimplemented method 'updateVehicle'");
    }
}

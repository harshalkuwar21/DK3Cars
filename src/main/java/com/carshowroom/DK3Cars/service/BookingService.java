package com.carshowroom.DK3Cars.service;

import com.carshowroom.DK3Cars.repository.BookingRepository;
import com.carshowroom.DK3Cars.dto.BookingDTO;
import com.carshowroom.DK3Cars.entity.Booking;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final BookingRepository repo;

    public List<BookingDTO> getAllBookings() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void updateStatus(Long id, String status) {
        Booking booking = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));

        booking.setStatus(status);
    }

    private BookingDTO toDTO(Booking b) {
        BookingDTO dto = new BookingDTO();

        dto.setId(b.getId());
        dto.setCustomerName(b.getCustomerName());
        dto.setPhone(b.getPhone());
        dto.setCarName(b.getCarName());
        dto.setCarImage(b.getCarImage());
        dto.setBookingDate(b.getBookingDate());
        dto.setPickupLocation(b.getPickupLocation());
        dto.setDropLocation(b.getDropLocation());
        dto.setStatus(b.getStatus());
        dto.setPrice(b.getPrice());
        dto.setFuelType(b.getFuelType());

        return dto;
    }
}

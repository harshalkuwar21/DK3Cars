package com.carshowroom.DK3Cars.service;

import com.carshowroom.DK3Cars.dto.DashboardResponseDTO;
import com.carshowroom.DK3Cars.dto.BookingDTO;
import com.carshowroom.DK3Cars.entity.Booking;
import com.carshowroom.DK3Cars.repository.BookingRepository;
import com.carshowroom.DK3Cars.repository.VehicleRepository;
import com.carshowroom.DK3Cars.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DashboardService {

    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    private final PaymentRepository paymentRepository;
    private final BookingService bookingService;

    /**
     * Get comprehensive dashboard data including stats and recent bookings
     */
    public DashboardResponseDTO getDashboardData() {
        DashboardResponseDTO response = new DashboardResponseDTO();

        // Count total cars
        response.setTotalCars(vehicleRepository.count());

        // Count total bookings
        long totalBookings = bookingRepository.count();
        response.setTotalBookings(totalBookings);

        // Count bookings by status
        response.setConfirmed(bookingRepository.countByStatus("CONFIRMED"));
        response.setRejected(bookingRepository.countByStatus("REJECTED"));
        response.setWaiting(bookingRepository.countByStatus("WAITING"));

        // Calculate payment statistics
        Double completedAmount = paymentRepository.sumByStatus("COMPLETED");
        Double pendingAmount = paymentRepository.sumByStatus("PENDING");
        Double totalAmount = completedAmount + pendingAmount;

        response.setCompletedPayments(completedAmount != null ? completedAmount : 0.0);
        response.setPendingPayments(pendingAmount != null ? pendingAmount : 0.0);
        response.setTotalSales(totalAmount);

        // Get recent bookings with details
        List<BookingDTO> bookingDetails = bookingRepository.findAll()
                .stream()
                .map(this::toBookingDTO)
                .collect(Collectors.toList());

        response.setBookings(bookingDetails);

        return response;
    }

    /**
     * Update booking status and return updated booking info
     */
    public Map<String, Object> updateBookingStatus(Long bookingId, String newStatus) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        booking.setStatus(newStatus);
        Booking updatedBooking = bookingRepository.save(booking);

        Map<String, Object> response = new HashMap<>();
        response.put("id", updatedBooking.getId());
        response.put("status", updatedBooking.getStatus());
        response.put("message", "Booking status updated successfully");

        return response;
    }

    /**
     * Convert Booking entity to BookingDTO with additional details
     */
    private BookingDTO toBookingDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();

        dto.setId(booking.getId());
        dto.setCustomerName(booking.getCustomerName());
        dto.setPhone(booking.getPhone());
        dto.setCarName(booking.getCarName());
        dto.setCarImage(booking.getCarImage());
        dto.setBookingDate(booking.getBookingDate());
        dto.setPickupLocation(booking.getPickupLocation());
        dto.setDropLocation(booking.getDropLocation());
        dto.setStatus(booking.getStatus());
        dto.setPrice(booking.getPrice());
        dto.setFuelType(booking.getFuelType());

        return dto;
    }
}

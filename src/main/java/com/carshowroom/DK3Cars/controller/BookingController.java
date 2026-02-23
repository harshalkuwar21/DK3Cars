package com.carshowroom.DK3Cars.controller;
import org.springframework.web.bind.annotation.*;
import com.carshowroom.DK3Cars.service.BookingService;
import com.carshowroom.DK3Cars.dto.BookingDTO;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // GET all bookings
    @GetMapping
    public List<BookingDTO> getBookings() {
        return service.getAllBookings();
    }

    // UPDATE booking status
    @PutMapping("/{id}/status")
    public void updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        service.updateStatus(id, body.get("status"));
    }
}

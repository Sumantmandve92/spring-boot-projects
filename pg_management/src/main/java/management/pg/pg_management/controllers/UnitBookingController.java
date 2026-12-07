package management.pg.pg_management.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import management.pg.pg_management.dto.requests.BookingRequest;
import management.pg.pg_management.dto.responses.BookingResponse;
import management.pg.pg_management.services.UnitBookingService;

@RestController
@RequestMapping("/api/bookings")
public class UnitBookingController {

    UnitBookingService unitBookingService;

    public UnitBookingController(UnitBookingService unitBookingService) {
        this.unitBookingService = unitBookingService;
    }

    @PostMapping
    public BookingResponse createBooking(@Valid @RequestBody BookingRequest request) {

        return unitBookingService.createBooking(request);
    }

    @GetMapping("/{bookingId}")
    public BookingResponse getBookingById(@PathVariable Long bookingId) {
        return unitBookingService.getBookingById(bookingId);
    }

    @GetMapping("/tenant/{tenantId}")
    public List<BookingResponse> getBookingsByTenantId(@PathVariable Long tenantId) {
        return unitBookingService.getBookingsByTenantId(tenantId);
    }

    @GetMapping("/unit/{unitId}")
    public List<BookingResponse> getBookingsByPropertyUnitId(@PathVariable Long unitId) {
        return unitBookingService.getBookingsByPropertyUnitId(unitId);
    }

    @PutMapping("/{bookingId}")
    public BookingResponse updateBooking(@PathVariable Long bookingId, @RequestBody BookingRequest request) {
        return unitBookingService.updateBooking(bookingId, request);
    }

    @PutMapping("/{bookingId}/cancel")
    public String cancelBooking(@PathVariable Long bookingId) {
        unitBookingService.cancelBooking(bookingId);
        return "Booking with ID " + bookingId + " canceled successfully";
    }

}

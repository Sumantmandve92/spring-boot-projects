package management.pg.pg_management.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.transaction.Transactional;
import management.pg.pg_management.dto.requests.BookingRequest;
import management.pg.pg_management.dto.responses.BookingResponse;
import management.pg.pg_management.entities.PropertyUnit;
import management.pg.pg_management.entities.Tenant;
import management.pg.pg_management.entities.UnitBooking;
import management.pg.pg_management.enums.BookingStatus;
import management.pg.pg_management.repositories.PropertyUnitRepository;
import management.pg.pg_management.repositories.TenantRepository;
import management.pg.pg_management.repositories.UnitBookingRepository;
import management.pg.pg_management.services.ServiceInterfaces.iUnitBookingService;
import management.pg.pg_management.utility.UpdateUtility;

@Service
public class UnitBookingService implements iUnitBookingService {

    private final UnitBookingRepository bookingRepository;
    private final TenantRepository tenantRepository;
    private final PropertyUnitRepository propertyUnitRepository;

    public UnitBookingService(
            UnitBookingRepository bookingRepository,
            TenantRepository tenantRepository,
            PropertyUnitRepository propertyUnitRepository) {

        this.bookingRepository = bookingRepository;
        this.tenantRepository = tenantRepository;
        this.propertyUnitRepository = propertyUnitRepository;
    }

    private static final List<BookingStatus> BLOCKING_STATUSES
            = List.of(
                    BookingStatus.PENDING,
                    BookingStatus.CONFIRMED,
                    BookingStatus.ACTIVE
            );

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        //Step-1: Validate dates
        if (request.getEndDate() != null
                && !request.getEndDate().isAfter(request.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date must be after start date"
            );
        }

        //Step-2: Fetch tenant
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tenant not found"
                ));

        // Step-3: Fetch property unit
        PropertyUnit propertyUnit = propertyUnitRepository
                .findById(request.getPropertyUnitId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Property unit not found"
                ));

        //Step-4: Check unit availability
        if (Boolean.FALSE.equals(propertyUnit.getAvailable())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Property unit is not available"
            );
        }
        LocalDate effectiveEndDate = request.getEndDate() != null
                ? request.getEndDate()
                : LocalDate.of(9999, 12, 31);
        //Step-5: Check overlapping bookings
        boolean alreadyBooked = bookingRepository.existsOverlappingBooking(
                propertyUnit.getId(),
                request.getStartDate(),
                effectiveEndDate,
                BLOCKING_STATUSES,
                null // No booking ID to exclude for new bookings
        );

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Property unit is already booked for these dates"
            );
        }

        // Create booking
        UnitBooking booking = new UnitBooking();

        booking.setTenant(tenant);
        booking.setPropertyUnit(propertyUnit);
        booking.setStartDate(request.getStartDate());
        booking.setEndDate(request.getEndDate());
        booking.setAgreedRent(request.getAgreedRent());

        // Backend controls initial status
        booking.setStatus(BookingStatus.PENDING);

        UnitBooking savedBooking = bookingRepository.save(booking);

        return mapToResponse(savedBooking);
    }

    @Override
    @Transactional
    public BookingResponse getBookingById(Long bookingId) {

        UnitBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));

        return mapToResponse(booking);
    }

    @Override
    @Transactional
    public List<BookingResponse> getBookingsByTenantId(Long tenantId) {

        if (!tenantRepository.existsById(tenantId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Tenant not found"
            );
        }

        return bookingRepository.findByTenantId(tenantId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<BookingResponse> getBookingsByPropertyUnitId(Long unitId) {

        if (!propertyUnitRepository.existsById(unitId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Property unit not found"
            );
        }

        return bookingRepository.findByPropertyUnitId(unitId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public void cancelBooking(Long bookingId) {

        UnitBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));

        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Completed booking cannot be cancelled"
            );
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Booking is already cancelled"
            );
        }

        booking.setStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public BookingResponse updateBooking(Long bookingId, BookingRequest request) {

        UnitBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found"));

        if (booking.getStatus() == BookingStatus.ACTIVE
                || booking.getStatus() == BookingStatus.COMPLETED
                || booking.getStatus() == BookingStatus.CANCELLED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot update booking in its current status");
        }

        if (request.getStartDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Start date is required");
        }

        if (request.getEndDate() != null
                && !request.getEndDate().isAfter(request.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date must be after start date");
        }
        LocalDate effectiveEndDate = request.getEndDate() != null
                ? request.getEndDate()
                : LocalDate.of(9999, 12, 31);

        boolean alreadyBooked = bookingRepository.existsOverlappingBookingForUpdate(
                booking.getPropertyUnit().getId(),
                request.getStartDate(),
                effectiveEndDate,
                BLOCKING_STATUSES,
                bookingId
        );

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Property unit is already booked for these dates");
        }
        UpdateUtility.updateIfNotNull(request.getStartDate(), booking::setStartDate);
        UpdateUtility.updateIfNotNull(request.getEndDate(), booking::setEndDate);
        UpdateUtility.updateIfNotNull(request.getAgreedRent(), booking::setAgreedRent);
        UpdateUtility.updateIfNotNull(request.getStatus(), booking::setStatus);

        UnitBooking updatedBooking = bookingRepository.save(booking);

        return mapToResponse(updatedBooking);
    }

    private BookingResponse mapToResponse(UnitBooking booking) {

        BookingResponse response = new BookingResponse();

        response.setId(booking.getId());

        response.setTenantId(booking.getTenant().getId());
        response.setTenantName(booking.getTenant().getFullName());

        response.setPropertyId(
                booking.getPropertyUnit().getProperty().getId()
        );

        response.setPropertyUnitId(
                booking.getPropertyUnit().getId()
        );

        response.setUnitNumber(
                booking.getPropertyUnit().getUnitNumber()
        );

        response.setStartDate(booking.getStartDate());
        response.setEndDate(booking.getEndDate());

        response.setAgreedRent(booking.getAgreedRent());

        response.setStatus(booking.getStatus());
        response.setCreatedAt(booking.getCreatedAt());

        return response;
    }
}

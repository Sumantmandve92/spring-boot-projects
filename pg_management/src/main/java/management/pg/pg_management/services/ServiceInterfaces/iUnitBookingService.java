package management.pg.pg_management.services.ServiceInterfaces;

import java.util.List;

import management.pg.pg_management.dto.requests.BookingRequest;
import management.pg.pg_management.dto.responses.BookingResponse;

public interface iUnitBookingService {

    BookingResponse createBooking(BookingRequest request);

    BookingResponse getBookingById(Long bookingId);

    List<BookingResponse> getBookingsByTenantId(Long tenantId);

    List<BookingResponse> getBookingsByPropertyUnitId(Long unitId);

    void cancelBooking(Long bookingId);

    BookingResponse updateBooking(Long bookingId, BookingRequest request);
}

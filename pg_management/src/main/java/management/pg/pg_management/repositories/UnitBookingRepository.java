package management.pg.pg_management.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import management.pg.pg_management.entities.UnitBooking;
import management.pg.pg_management.enums.BookingStatus;

public interface UnitBookingRepository extends JpaRepository<UnitBooking, Long> {

    List<UnitBooking> findByTenantId(Long tenantId);

    List<UnitBooking> findByPropertyUnitId(Long propertyUnitId);

    boolean existsByPropertyUnitIdAndStatus(
            Long propertyUnitId,
            BookingStatus status
    );

    @Query("""
    SELECT COUNT(b) > 0
    FROM UnitBooking b
    WHERE b.propertyUnit.id = :unitId
    AND b.status IN :statuses
    AND b.startDate < :endDate
    AND (b.endDate IS NULL OR b.endDate > :startDate)
""")
    boolean existsOverlappingBooking(
            @Param("unitId") Long unitId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("statuses") List<BookingStatus> statuses,
            @Param("bookingId") Long bookingId
    );

    @Query("""
    SELECT COUNT(b) > 0
    FROM UnitBooking b
    WHERE b.propertyUnit.id = :unitId
    AND b.status IN :statuses
    AND b.startDate < :endDate
    AND (b.endDate IS NULL OR b.endDate > :startDate)
    AND b.id <> :bookingId
""")
    boolean existsOverlappingBookingForUpdate(
            @Param("unitId") Long unitId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("statuses") List<BookingStatus> statuses,
            @Param("bookingId") Long bookingId
    );
}

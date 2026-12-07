package management.pg.pg_management.dto.requests;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.BookingStatus;

@Getter
@Setter
@NoArgsConstructor
public class BookingRequest {

    @NotNull(message = "Tenant ID is required")
    private Long tenantId;

    @NotNull(message = "Property unit ID is required")
    private Long propertyUnitId;

    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;
    @FutureOrPresent(message = "End date cannot be in the past")
    private LocalDate endDate;

    private BookingStatus status;

    @NotNull(message = "Agreed rent is required")
    @DecimalMin(value = "0.01", message = "Rent must be greater than zero")
    private BigDecimal agreedRent;
}

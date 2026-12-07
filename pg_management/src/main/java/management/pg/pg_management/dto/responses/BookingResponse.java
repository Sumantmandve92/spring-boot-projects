package management.pg.pg_management.dto.responses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.BookingStatus;

@Getter
@Setter
@NoArgsConstructor
public class BookingResponse {

    private Long id;

    private Long tenantId;
    private String tenantName;

    private Long propertyId;
    private Long propertyUnitId;
    private String unitNumber;

    private LocalDate startDate;
    private LocalDate endDate;

    private BigDecimal agreedRent;
    private BigDecimal securityDeposit;

    private BookingStatus status;

    private LocalDateTime createdAt;
}

package management.pg.pg_management.dto.requests;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.UnitType;

@Getter
@Setter
@NoArgsConstructor
public class PropertyUnitRequest {

    @NotBlank(message = "Unit number is required")
    private String unitNumber;

    @NotNull(message = "Unit type is required")
    private UnitType unitType;

    @NotNull(message = "Rent is required")
    @DecimalMin(value = "0.0", message = "Rent cannot be negative")
    private BigDecimal rent;
    private Boolean available;
    private String description;
}

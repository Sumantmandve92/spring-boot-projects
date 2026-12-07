package management.pg.pg_management.dto.responses;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.UnitType;

@Getter
@Setter
@NoArgsConstructor
public class PropertyUnitResponse {

    private Long id;
    private String unitNumber;
    private UnitType unitType;
    private BigDecimal rent;
    private String description;
    private Boolean available;
    private Long propertyId;
}

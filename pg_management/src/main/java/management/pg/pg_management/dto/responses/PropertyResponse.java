package management.pg.pg_management.dto.responses;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.PropertyType;

@Getter
@Setter
@NoArgsConstructor
public class PropertyResponse {

    private Long id;
    private String propertyName;
    private PropertyType propertyType;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

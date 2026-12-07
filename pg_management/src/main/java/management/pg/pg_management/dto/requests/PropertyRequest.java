package management.pg.pg_management.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.PropertyType;

@Getter
@Setter
@NoArgsConstructor
public class PropertyRequest {

    @NotBlank(message = "Property name is required")
    @Size(max = 150, message = "Property name cannot exceed 150 characters")
    private String propertyName;
    //*****************************************************
    @NotNull(message = "Property type is required")
    private PropertyType propertyType;
    //*****************************************************
    @NotBlank(message = "Address is required")
    private String address;
    //*****************************************************
    @NotBlank(message = "City is required")
    private String city;
    //*****************************************************
    @NotBlank(message = "State is required")
    private String state;
    //*****************************************************
    @NotBlank(message = "Pincode is required")
    private String pincode;
    //*****************************************************

    private String description;
}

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
import management.pg.pg_management.dto.requests.PropertyUnitRequest;
import management.pg.pg_management.dto.responses.PropertyUnitResponse;
import management.pg.pg_management.services.PropertyUnitService;

@RestController
@RequestMapping("/api/property-unit")
public class PropertyUnitController {

    private final PropertyUnitService propertyUnitService;

    public PropertyUnitController(PropertyUnitService propertyUnitService) {
        this.propertyUnitService = propertyUnitService;
    }

    @PostMapping("/add/{propertyId}")
    public PropertyUnitResponse addProperty(
            @Valid
            @PathVariable Long propertyId,
            @RequestBody PropertyUnitRequest request) {

        return propertyUnitService.addPropertyUnit(request, propertyId);
    }

    @GetMapping("/all-property-units/{propertyId}")
    public List<PropertyUnitResponse> getAllPropertyUnits(@PathVariable Long propertyId) {
        return propertyUnitService.getPropertyUnitsByPropertyId(propertyId);
    }

    @PutMapping("/update-property-unit/{unitId}/{propertyId}")
    public PropertyUnitResponse putMethodName(@PathVariable Long unitId, @PathVariable Long propertyId, @RequestBody PropertyUnitRequest request) {

        return propertyUnitService.updatePropertyUnit(unitId, propertyId, request);
    }

}

package management.pg.pg_management.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import management.pg.pg_management.dto.requests.PropertyRequest;
import management.pg.pg_management.dto.responses.PropertyResponse;
import management.pg.pg_management.services.PropertyService;

@RestController
@RequestMapping("/api/property")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping("/add/{propertyManagerId}")
    public PropertyResponse addProperty(
            @Valid
            @PathVariable Long propertyManagerId,
            @Valid @RequestBody PropertyRequest request) {

        return propertyService.addProperty(request, propertyManagerId);
    }

    @GetMapping("/{propertyManagerId}")
    public List<PropertyResponse> getMyProperties(@PathVariable Long propertyManagerId) {
        return propertyService.getMyProperties(propertyManagerId);
    }

    @PutMapping("/update/{propertyId}/{propertyManagerId}")
    public PropertyResponse updateMyProperty(@PathVariable Long propertyId, @PathVariable Long propertyManagerId, @RequestBody PropertyRequest request) {
        return propertyService.updateProperty(propertyId, propertyManagerId, request);

    }

    @DeleteMapping("/delete/{propertyId}/{propertyManagerId}")
    public void deleteProperty(@PathVariable Long propertyId, @PathVariable Long propertyManagerId) {
        propertyService.deleteProperty(propertyId, propertyManagerId);
    }
}

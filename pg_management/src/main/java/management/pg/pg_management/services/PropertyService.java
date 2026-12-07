package management.pg.pg_management.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import management.pg.pg_management.dto.requests.PropertyRequest;
import management.pg.pg_management.dto.responses.PropertyResponse;
import management.pg.pg_management.entities.Property;
import management.pg.pg_management.entities.PropertyManager;
import management.pg.pg_management.repositories.PropertyManagerRepository;
import management.pg.pg_management.repositories.PropertyRepository;
import management.pg.pg_management.services.ServiceInterfaces.iPropertyService;
import management.pg.pg_management.utility.UpdateUtility;

@Service
public class PropertyService implements iPropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyManagerRepository propertyManagerRepository;

    public PropertyService(PropertyRepository propertyRepository, PropertyManagerRepository propertyManagerRepository) {
        this.propertyRepository = propertyRepository;
        this.propertyManagerRepository = propertyManagerRepository;
    }

    @Override
    public PropertyResponse addProperty(PropertyRequest request, Long propertyManagerId) {
        PropertyManager manager = propertyManagerRepository
                .findById(propertyManagerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Property manager not found"
                ));
        Property property = new Property();
        property.setPropertyName(request.getPropertyName());
        property.setPropertyType(request.getPropertyType());
        property.setAddress(request.getAddress());
        property.setCity(request.getCity());
        property.setState(request.getState());
        property.setPincode(request.getPincode());
        property.setDescription(request.getDescription());
        property.setPropertyManager(manager);
        Property savedProperty = propertyRepository.save(property);

        return mapToResponse(savedProperty);
    }

    @Override
    public List<PropertyResponse> getAllProperties() {
        //for admin role, to get all properties
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<PropertyResponse> getMyProperties(Long propertyManagerId) {
        //for property manager role, to get properties managed by the logged-in property manager
        List<Property> properties
                = propertyRepository.findByPropertyManagerId(propertyManagerId);
        return properties.stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public PropertyResponse getPropertyById(Long propertyId, Long propertyManagerId) {
        Property property = findPropertyByIdAndManager(propertyId, propertyManagerId);
        return mapToResponse(property);
    }

    @Override
    public PropertyResponse updateProperty(Long propertyId, Long propertyManagerId, PropertyRequest request) {
        // Ensure the property manager has access to this property
        Property property = findPropertyByIdAndManager(propertyId, propertyManagerId);
        UpdateUtility.updateIfNotNull(request.getPropertyName(), property::setPropertyName);
        UpdateUtility.updateIfNotNull(request.getPropertyType(), property::setPropertyType);
        UpdateUtility.updateIfNotNull(request.getAddress(), property::setAddress);
        UpdateUtility.updateIfNotNull(request.getCity(), property::setCity);
        UpdateUtility.updateIfNotNull(request.getState(), property::setState);
        UpdateUtility.updateIfNotNull(request.getPincode(), property::setPincode);
        UpdateUtility.updateIfNotNull(request.getDescription(), property::setDescription);

        Property updatedProperty = propertyRepository.save(property);

        return mapToResponse(updatedProperty);
    }

    @Override
    public void deleteProperty(Long propertyId, Long propertyManagerId) {
        // Ensure the property manager has access to this property
        findPropertyByIdAndManager(propertyId, propertyManagerId);
        propertyRepository.deleteById(propertyId);
    }
    // Convert Entity to Response DTO

    private Property findPropertyByIdAndManager(Long propertyId, Long propertyManagerId) {
        return propertyRepository.findByIdAndPropertyManagerId(propertyId, propertyManagerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "You do not have access to this property"
                ));
    }

    private PropertyResponse mapToResponse(Property property) {

        PropertyResponse response = new PropertyResponse();
        response.setId(property.getId());
        response.setPropertyName(property.getPropertyName());
        response.setPropertyType(property.getPropertyType());
        response.setAddress(property.getAddress());
        response.setCity(property.getCity());
        response.setState(property.getState());
        response.setPincode(property.getPincode());
        response.setDescription(property.getDescription());
        response.setCreatedAt(property.getCreatedAt());
        response.setUpdatedAt(property.getUpdatedAt());

        return response;
    }

}

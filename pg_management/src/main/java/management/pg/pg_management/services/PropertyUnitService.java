package management.pg.pg_management.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import management.pg.pg_management.dto.requests.PropertyUnitRequest;
import management.pg.pg_management.dto.responses.PropertyUnitResponse;
import management.pg.pg_management.entities.Property;
import management.pg.pg_management.entities.PropertyUnit;
import management.pg.pg_management.repositories.PropertyRepository;
import management.pg.pg_management.repositories.PropertyUnitRepository;
import management.pg.pg_management.services.ServiceInterfaces.iPropertyUnitService;
import management.pg.pg_management.utility.UpdateUtility;

@Service
public class PropertyUnitService implements iPropertyUnitService {

    private final PropertyUnitRepository propertyUnitRepository;
    private final PropertyRepository propertyRepository;

    public PropertyUnitService(
            PropertyUnitRepository propertyUnitRepository,
            PropertyRepository propertyRepository) {
        this.propertyUnitRepository = propertyUnitRepository;
        this.propertyRepository = propertyRepository;
    }

    @Override
    public PropertyUnitResponse addPropertyUnit(PropertyUnitRequest request, Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property not found"));

        PropertyUnit propertyUnit = new PropertyUnit();

        propertyUnit.setUnitNumber(request.getUnitNumber());
        propertyUnit.setUnitType(request.getUnitType());
        propertyUnit.setRent(request.getRent());
        propertyUnit.setDescription(request.getDescription());
        propertyUnit.setAvailable(true);
        propertyUnit.setProperty(property);

        PropertyUnit savedUnit = propertyUnitRepository.save(propertyUnit);

        return mapToResponse(savedUnit);
    }

    @Override
    public List<PropertyUnitResponse> getPropertyUnitsByPropertyId(Long propertyId) {
        if (!propertyRepository.existsById(propertyId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Property not found");
        }

        return propertyUnitRepository.findByPropertyId(propertyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public PropertyUnitResponse getPropertyUnitById(Long unitId, Long propertyId) {
        PropertyUnit propertyUnit = propertyUnitRepository
                .findByIdAndPropertyId(unitId, propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property unit not found"));

        return mapToResponse(propertyUnit);
    }

    @Override
    public PropertyUnitResponse updatePropertyUnit(Long unitId, Long propertyId, PropertyUnitRequest request) {
        findPropertyUnitByIdAndProperty(unitId, propertyId); // Ensure the unit belongs to the specified property
        PropertyUnit propertyUnit = propertyUnitRepository
                .findByIdAndPropertyId(unitId, propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property unit not found"));
        UpdateUtility.updateIfNotNull(request.getUnitNumber(), propertyUnit::setUnitNumber);
        UpdateUtility.updateIfNotNull(request.getUnitType(), propertyUnit::setUnitType);
        UpdateUtility.updateIfNotNull(request.getRent(), propertyUnit::setRent);
        UpdateUtility.updateIfNotNull(request.getDescription(), propertyUnit::setDescription);
        UpdateUtility.updateIfNotNull(request.getAvailable(), propertyUnit::setAvailable);
        PropertyUnit updatedUnit = propertyUnitRepository.save(propertyUnit);

        return mapToResponse(updatedUnit);
    }

    @Override
    public void deletePropertyUnit(Long unitId, Long propertyId) {
        findPropertyUnitByIdAndProperty(unitId, propertyId);
        propertyUnitRepository.deleteById(unitId);
    }

    private PropertyUnit findPropertyUnitByIdAndProperty(Long unitId, Long propertyId) {
        return propertyUnitRepository.findByIdAndPropertyId(unitId, propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "This property unit does not belong to the specified property"
                ));
    }

    private PropertyUnitResponse mapToResponse(PropertyUnit propertyUnit) {

        PropertyUnitResponse response = new PropertyUnitResponse();

        response.setId(propertyUnit.getId());
        response.setUnitNumber(propertyUnit.getUnitNumber());
        response.setUnitType(propertyUnit.getUnitType());
        response.setRent(propertyUnit.getRent());
        response.setDescription(propertyUnit.getDescription());
        response.setAvailable(propertyUnit.getAvailable());
        response.setPropertyId(propertyUnit.getProperty().getId());

        return response;
    }
}

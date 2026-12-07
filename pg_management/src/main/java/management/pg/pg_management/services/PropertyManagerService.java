package management.pg.pg_management.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import management.pg.pg_management.dto.requests.PropertyManagerRequest;
import management.pg.pg_management.dto.responses.PropertyManagerResponse;
import management.pg.pg_management.entities.PropertyManager;
import management.pg.pg_management.repositories.PropertyManagerRepository;
import management.pg.pg_management.services.ServiceInterfaces.iPropertyManagerService;
import management.pg.pg_management.utility.UpdateUtility;

@Service
public class PropertyManagerService implements iPropertyManagerService {

    PropertyManagerRepository propertyManagerRepository;

    public PropertyManagerService(PropertyManagerRepository propertyManagerRepository) {
        this.propertyManagerRepository = propertyManagerRepository;
    }

    @Override
    public PropertyManagerResponse signUpPM(PropertyManagerRequest request) {
        if (this.propertyManagerRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Property manager with email " + request.getEmail() + " already exists"
            );
        }
        PropertyManager pm = new PropertyManager();
        UpdateUtility.updateIfNotNull(request.getFullName(), pm::setFullName);
        UpdateUtility.updateIfNotNull(request.getEmail(), pm::setEmail);
        UpdateUtility.updateIfNotNull(request.getMobileNumber(), pm::setMobileNumber);
        UpdateUtility.updateIfNotNull(request.getAddress(), pm::setAddress);

        PropertyManager savedPropertyManager = propertyManagerRepository.save(pm);

        return mapToResponse(savedPropertyManager);
    }

    @Override
    public List<PropertyManagerResponse> getAllPropertyManagers() {
        // for admin role, to get all property managers
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public PropertyManagerResponse getPropertyManagerById(Long id) {
        PropertyManager pm = this.propertyManagerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property manager not found with id: " + id));

        return mapToResponse(pm);
    }

    @Override
    public PropertyManagerResponse updatePropertyManager(Long id, PropertyManagerRequest request) {
        PropertyManager pm = this.propertyManagerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property manager not found with id: " + id));
        UpdateUtility.updateIfNotNull(request.getFullName(), pm::setFullName);
        UpdateUtility.updateIfNotNull(request.getEmail(), pm::setEmail);
        UpdateUtility.updateIfNotNull(request.getMobileNumber(), pm::setMobileNumber);
        UpdateUtility.updateIfNotNull(request.getAddress(), pm::setAddress);

        PropertyManager updatedPropertyManager = this.propertyManagerRepository.save(pm);

        return mapToResponse(updatedPropertyManager);
    }

    @Override
    public void deletePropertyManager(Long id) {
        this.propertyManagerRepository.deleteById(id);
    }

    private PropertyManagerResponse mapToResponse(PropertyManager savedPropertyManager) {
        PropertyManagerResponse response = new PropertyManagerResponse();
        response.setId(savedPropertyManager.getId());
        response.setFullName(savedPropertyManager.getFullName());
        response.setEmail(savedPropertyManager.getEmail());
        response.setMobileNumber(savedPropertyManager.getMobileNumber());
        response.setAddress(savedPropertyManager.getAddress());
        return response;
    }
}

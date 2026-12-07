package management.pg.pg_management.services.ServiceInterfaces;

import java.util.List;

import management.pg.pg_management.dto.requests.PropertyRequest;
import management.pg.pg_management.dto.responses.PropertyResponse;

public interface iPropertyService {

    PropertyResponse addProperty(PropertyRequest request, Long propertyManagerId);

    List<PropertyResponse> getAllProperties();

    List<PropertyResponse> getMyProperties(Long propertyManagerId);

    PropertyResponse getPropertyById(Long propertyId, Long propertyManagerId);

    PropertyResponse updateProperty(Long propertyId, Long propertyManagerId, PropertyRequest request);

    void deleteProperty(Long propertyId, Long propertyManagerId);
}

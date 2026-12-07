package management.pg.pg_management.services.ServiceInterfaces;

import java.util.List;

import management.pg.pg_management.dto.requests.PropertyUnitRequest;
import management.pg.pg_management.dto.responses.PropertyUnitResponse;

public interface iPropertyUnitService {

    PropertyUnitResponse addPropertyUnit(PropertyUnitRequest request, Long propertyId);

    List<PropertyUnitResponse> getPropertyUnitsByPropertyId(Long propertyId);

    PropertyUnitResponse getPropertyUnitById(Long unitId, Long propertyId);

    PropertyUnitResponse updatePropertyUnit(Long unitId, Long propertyId, PropertyUnitRequest request);

    void deletePropertyUnit(Long unitId, Long propertyId);
}

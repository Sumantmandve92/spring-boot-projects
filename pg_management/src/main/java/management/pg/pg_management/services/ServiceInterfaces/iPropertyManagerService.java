package management.pg.pg_management.services.ServiceInterfaces;

import java.util.List;

import management.pg.pg_management.dto.requests.PropertyManagerRequest;
import management.pg.pg_management.dto.responses.PropertyManagerResponse;

public interface iPropertyManagerService {

    PropertyManagerResponse signUpPM(PropertyManagerRequest request);

    List<PropertyManagerResponse> getAllPropertyManagers();

    PropertyManagerResponse getPropertyManagerById(Long id);

    PropertyManagerResponse updatePropertyManager(Long id, PropertyManagerRequest request);

    void deletePropertyManager(Long id);
}

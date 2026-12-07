package management.pg.pg_management.services.ServiceInterfaces;

import java.util.List;

import management.pg.pg_management.dto.requests.TenantRequest;
import management.pg.pg_management.dto.responses.TenantResponse;

public interface iTenantService {

    TenantResponse signUpTenant(TenantRequest request);

    List<TenantResponse> getAllTenants();

    TenantResponse getTenantById(Long id);

    TenantResponse updateTenant(Long id, TenantRequest request);

    void deleteTenant(Long id);
}

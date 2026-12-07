package management.pg.pg_management.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import management.pg.pg_management.dto.requests.TenantRequest;
import management.pg.pg_management.dto.responses.TenantResponse;
import management.pg.pg_management.entities.Tenant;
import management.pg.pg_management.repositories.TenantRepository;
import management.pg.pg_management.services.ServiceInterfaces.iTenantService;
import management.pg.pg_management.utility.UpdateUtility;

@Service
public class TenantService implements iTenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Override
    public TenantResponse signUpTenant(TenantRequest request) {
        if (this.tenantRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tenant with email " + request.getEmail() + " already exists");
        }
        Tenant tn = new Tenant();
        UpdateUtility.updateIfNotNull(request.getFullName(), tn::setFullName);
        UpdateUtility.updateIfNotNull(request.getEmail(), tn::setEmail);
        UpdateUtility.updateIfNotNull(request.getMobileNumber(), tn::setMobileNumber);
        UpdateUtility.updateIfNotNull(request.getEmergencyContact(), tn::setEmergencyContact);
        UpdateUtility.updateIfNotNull(request.getDateOfBirth(), tn::setDateOfBirth);

        Tenant savedTenant = tenantRepository.save(tn);

        return mapToResponse(savedTenant);
    }

    @Override
    public List<TenantResponse> getAllTenants() {
        System.out.println("TenantService.getAllTenants()");
        return tenantRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TenantResponse getTenantById(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tenant not found with id: " + id));

        return mapToResponse(tenant);
    }

    @Override
    public TenantResponse updateTenant(Long id, TenantRequest request) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tenant not found"));
        UpdateUtility.updateIfNotNull(request.getFullName(), tenant::setFullName);
        UpdateUtility.updateIfNotNull(request.getEmail(), tenant::setEmail);
        UpdateUtility.updateIfNotNull(request.getMobileNumber(), tenant::setMobileNumber);
        UpdateUtility.updateIfNotNull(request.getEmergencyContact(), tenant::setEmergencyContact);
        UpdateUtility.updateIfNotNull(request.getDateOfBirth(), tenant::setDateOfBirth);
        Tenant updatedTenant = tenantRepository.save(tenant);

        return mapToResponse(updatedTenant);
    }

    @Override
    public void deleteTenant(Long id) {
        tenantRepository.deleteById(id);

    }
    // Convert Entity to Response DTO

    private TenantResponse mapToResponse(Tenant tenant) {

        TenantResponse response = new TenantResponse();
        response.setId(tenant.getId());
        response.setFullName(tenant.getFullName());
        response.setEmail(tenant.getEmail());
        response.setMobileNumber(tenant.getMobileNumber());
        response.setEmergencyContact(tenant.getEmergencyContact());
        response.setDateOfBirth(tenant.getDateOfBirth());
        response.setCreatedAt(tenant.getCreatedAt());

        return response;
    }

}

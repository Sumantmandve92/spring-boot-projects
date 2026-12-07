package management.pg.pg_management.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import management.pg.pg_management.dto.requests.TenantRequest;
import management.pg.pg_management.dto.responses.TenantResponse;
import management.pg.pg_management.services.TenantService;

@RestController
@RequestMapping("/api/tenant")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    // Create tenant
    @PostMapping
    public ResponseEntity<TenantResponse> signUpTenant(@Valid @RequestBody TenantRequest request) {
        //need to handle concurrency issue when two requests with same email come at the same time
        TenantResponse response = tenantService.signUpTenant(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get all tenants
    @GetMapping
    public ResponseEntity<List<TenantResponse>> getAllTenants() {

        return ResponseEntity.ok(tenantService.getAllTenants());
    }

    // Get tenant by ID
    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getTenantById(
            @PathVariable Long id) {

        return ResponseEntity.ok(tenantService.getTenantById(id));
    }

    // Update tenant
    @PutMapping("/{id}")
    public ResponseEntity<TenantResponse> updateTenant(
            @PathVariable Long id,
            @RequestBody TenantRequest request) {

        return ResponseEntity.ok(tenantService.updateTenant(id, request));
    }

    // Delete tenant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTenant(@PathVariable Long id) {

        tenantService.deleteTenant(id);

        return ResponseEntity.noContent().build();
    }
}

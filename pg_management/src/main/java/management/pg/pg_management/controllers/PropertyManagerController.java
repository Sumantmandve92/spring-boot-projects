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
import management.pg.pg_management.dto.requests.PropertyManagerRequest;
import management.pg.pg_management.dto.responses.PropertyManagerResponse;
import management.pg.pg_management.services.PropertyManagerService;

@RestController
@RequestMapping("/api/pm")
public class PropertyManagerController {

    private final PropertyManagerService propertyManagerService;

    public PropertyManagerController(PropertyManagerService propertyManagerService) {
        this.propertyManagerService = propertyManagerService;
    }
    // Create tenant

    @PostMapping
    public ResponseEntity<PropertyManagerResponse> signUpPM(@Valid @RequestBody PropertyManagerRequest request) {
        //need to handle concurrency issue when two requests with same email come at the same time
        PropertyManagerResponse response = propertyManagerService.signUpPM(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get all tenants
    @GetMapping
    public ResponseEntity<List<PropertyManagerResponse>> getAllPropertyManagers() {

        return ResponseEntity.ok(propertyManagerService.getAllPropertyManagers());
    }

    // Get tenant by ID
    @GetMapping("/{id}")
    public ResponseEntity<PropertyManagerResponse> getPropertyManagerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(propertyManagerService.getPropertyManagerById(id));
    }

    // Update tenant
    @PutMapping("/{id}")
    public ResponseEntity<PropertyManagerResponse> updatePropertyManager(
            @PathVariable Long id,
            @RequestBody PropertyManagerRequest request) {

        return ResponseEntity.ok(propertyManagerService.updatePropertyManager(id, request));
    }

    // Delete tenant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePropertyManager(@PathVariable Long id) {

        propertyManagerService.deletePropertyManager(id);

        return ResponseEntity.noContent().build();
    }
}

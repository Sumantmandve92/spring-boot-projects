package management.pg.pg_management.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import management.pg.pg_management.dto.requests.PropertyManagerRequest;
import management.pg.pg_management.dto.responses.PropertyManagerResponse;
import management.pg.pg_management.entities.PropertyManager;
import management.pg.pg_management.repositories.PropertyManagerRepository;

@ExtendWith(MockitoExtension.class)
class PropertyManagerServiceTest {

    @Mock
    private PropertyManagerRepository propertyManagerRepository;

    @InjectMocks
    private PropertyManagerService propertyManagerService;

    @Test
    void signUpPM_shouldCreatePropertyManager() {
//create a mock PropertyManagerRequest
        PropertyManagerRequest request = new PropertyManagerRequest();
        request.setFullName("Sumant Mandve");
        request.setEmail("sumant@gmail.com");
        request.setMobileNumber("9876543210");
        request.setAddress("Pune");
//mock the repository behavior
        when(propertyManagerRepository.existsByEmail(request.getEmail()))
                .thenReturn(false);
// mock the save method to return a PropertyManager with an ID
        when(propertyManagerRepository.save(any(PropertyManager.class)))
                .thenAnswer(invocation -> {
                    PropertyManager pm = invocation.getArgument(0);
                    pm.setId(1L);
                    return pm;
                });
//call the service method
        PropertyManagerResponse response = propertyManagerService.signUpPM(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Sumant Mandve", response.getFullName());
        assertEquals("sumant@gmail.com", response.getEmail());

        verify(propertyManagerRepository).existsByEmail("sumant@gmail.com");
        verify(propertyManagerRepository).save(any(PropertyManager.class));
    }

    @Test
    void signUpPM_shouldThrowExceptionWhenEmailAlreadyExists() {

        PropertyManagerRequest request = new PropertyManagerRequest();
        request.setEmail("sumant@gmail.com");

        when(propertyManagerRepository.existsByEmail(request.getEmail()))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> propertyManagerService.signUpPM(request)
        );

        assertEquals(409, exception.getStatusCode().value());

        verify(propertyManagerRepository, never()).save(any(PropertyManager.class));
    }
}

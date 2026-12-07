package management.pg.pg_management.dto.responses;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TenantResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobileNumber;
    private String emergencyContact;
    private LocalDate dateOfBirth;
    private LocalDateTime createdAt;

}

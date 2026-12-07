package management.pg.pg_management.dto.responses;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PropertyManagerResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobileNumber;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

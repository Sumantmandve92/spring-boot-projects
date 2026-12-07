package management.pg.pg_management.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //*****************************************************
    @Column(nullable = false, length = 100)
    private String fullName;
    //*****************************************************
    @Column(nullable = false, unique = true, length = 150)
    private String email;
    //*****************************************************
    @Column(nullable = false, length = 15)
    private String mobileNumber;
    //*****************************************************
    @Column(length = 15)
    private String emergencyContact;
    //*****************************************************
    private LocalDate dateOfBirth;
    //*****************************************************
    @OneToMany(mappedBy = "tenant")
    private List<UnitBooking> bookings = new ArrayList<>();
    //*****************************************************
    private LocalDateTime createdAt;
    //*****************************************************
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}

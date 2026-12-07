package management.pg.pg_management.entities;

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
@Table(name = "property_managers")
@Getter
@Setter
@NoArgsConstructor
public class PropertyManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //*****************************************************
    @Column(nullable = false)
    private String fullName;
    //*****************************************************
    @Column(nullable = false, unique = true)
    private String email;
    //*****************************************************
    @Column(nullable = false)
    private String mobileNumber;
    //*****************************************************
    private String address;
    //*****************************************************
    @OneToMany(mappedBy = "propertyManager")
    private List<Property> properties = new ArrayList<>();
    //*****************************************************
    @Column(nullable = false, updatable = false)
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

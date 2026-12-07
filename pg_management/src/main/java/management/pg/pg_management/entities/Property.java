package management.pg.pg_management.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.PropertyType;

@Entity
@Table(name = "properties")
@Getter
@Setter
@NoArgsConstructor
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //*****************************************************
    @Column(nullable = false)
    private String propertyName;
    //*****************************************************
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyType propertyType;
    //*****************************************************
    @Column(nullable = false)
    private String address;
    //*****************************************************
    @Column(nullable = false)
    private String city;
    //*****************************************************
    private String state;
    //*****************************************************
    private String pincode;
    //*****************************************************
    private String description;
    //*****************************************************
    // Foreign key to PropertyManager entity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_manager_id", nullable = false)
    private PropertyManager propertyManager;
    //*****************************************************
    @OneToMany(mappedBy = "property")
    private List<PropertyUnit> propertyUnits = new ArrayList<>();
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

package management.pg.pg_management.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import management.pg.pg_management.enums.BookingStatus;

@Entity
@Table(name = "unit_bookings")
@Getter
@Setter
@NoArgsConstructor
public class UnitBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //*****************************************************
    @Column(nullable = false)
    private LocalDate startDate;
    //*****************************************************
    private LocalDate endDate;
    //*****************************************************
    @Column(nullable = false)
    private BigDecimal agreedRent;
    //*****************************************************
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    //*****************************************************
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;
    //*****************************************************
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_unit_id", nullable = false)
    private PropertyUnit propertyUnit;
    //*****************************************************
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    //*****************************************************

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

package management.pg.pg_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import management.pg.pg_management.entities.PropertyUnit;

public interface PropertyUnitRepository extends JpaRepository<PropertyUnit, Long> {

    List<PropertyUnit> findByPropertyId(Long propertyId);

    Optional<PropertyUnit> findByIdAndPropertyId(Long unitId, Long propertyId);
}

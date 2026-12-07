package management.pg.pg_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import management.pg.pg_management.entities.Property;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {

    List<Property> findByPropertyManagerId(Long propertyManagerId);

    Optional<Property> findByIdAndPropertyManagerId(
            Long propertyId,
            Long propertyManagerId
    );
}

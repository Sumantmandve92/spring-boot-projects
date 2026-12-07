package management.pg.pg_management.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import management.pg.pg_management.entities.PropertyManager;

@Repository
public interface PropertyManagerRepository extends JpaRepository<PropertyManager, Long> {

    boolean existsByEmail(String email);

}

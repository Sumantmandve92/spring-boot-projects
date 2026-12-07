package management.pg.pg_management.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import management.pg.pg_management.entities.Tenant;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

    /*
    Tenant → Entity that this repository manages.
    Long → Data type of the primary key (id).
     */
    boolean existsByEmail(String email);

}

package aplicaciones.edu.mx.aplicacionesAli.repositories;

import aplicaciones.edu.mx.aplicacionesAli.models.permits.BeanPermit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeanPermitRepository extends JpaRepository<BeanPermit, Long> {
}
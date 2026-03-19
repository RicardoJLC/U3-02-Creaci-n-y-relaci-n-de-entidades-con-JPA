package aplicaciones.edu.mx.aplicacionesAli.repositories;

import aplicaciones.edu.mx.aplicacionesAli.models.Guardia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeanGuardiaRepository extends JpaRepository<Guardia, Long> {
}
package aplicaciones.edu.mx.aplicacionesAli.repositories;

import aplicaciones.edu.mx.aplicacionesAli.models.RecursosHumanos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeanRecursosHumanosRepository extends JpaRepository<RecursosHumanos, Long> {
}
package aplicaciones.edu.mx.aplicacionesAli.repositories;

import aplicaciones.edu.mx.aplicacionesAli.models.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeanDocenteRepository extends JpaRepository<Docente, Long> {
}
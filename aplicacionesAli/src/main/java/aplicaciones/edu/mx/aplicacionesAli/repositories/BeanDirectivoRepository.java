package aplicaciones.edu.mx.aplicacionesAli.repositories;

import aplicaciones.edu.mx.aplicacionesAli.models.Directivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeanDirectivoRepository extends JpaRepository<Directivo, Long> {
}
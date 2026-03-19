package aplicaciones.edu.mx.aplicacionesAli.models;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "recursos_humanos")
@Data
public class RecursosHumanos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String extensionTelefonica;

    // Relación para ver a quiénes gestiona (Opcional/Bidireccional)
    @OneToMany(mappedBy = "recursosHumanos")
    private List<Docente> docentes;
}
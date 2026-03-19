package aplicaciones.edu.mx.aplicacionesAli.models.phone;

import aplicaciones.edu.mx.aplicacionesAli.models.Docente;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "phone")
@Data
public class BeanPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    @ManyToOne
    @JoinColumn(name = "id_docente", nullable = false)
    private Docente docente;
}
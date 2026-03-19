package aplicaciones.edu.mx.aplicacionesAli.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "docentes")
@Data
public class Docente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String cedula;
    private String materia;

    @ManyToOne
    @JoinColumn(name = "id_recursos_humanos")
    private RecursosHumanos recursosHumanos;
}
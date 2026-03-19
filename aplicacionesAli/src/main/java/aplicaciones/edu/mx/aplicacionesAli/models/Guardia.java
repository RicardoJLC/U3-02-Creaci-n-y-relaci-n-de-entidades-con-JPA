package aplicaciones.edu.mx.aplicacionesAli.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "guardias")
@Data
public class Guardia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String turno; // Matutino o Vespertino

    @ManyToOne
    @JoinColumn(name = "id_recursos_humanos")
    private RecursosHumanos recursosHumanos;
}
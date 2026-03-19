package aplicaciones.edu.mx.aplicacionesAli.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "directivos")
@Data
public class Directivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String cargo; // Rector, Director, etc.

    @ManyToOne
    @JoinColumn(name = "id_superadmin")
    private Superadministrador superadministrador;
}
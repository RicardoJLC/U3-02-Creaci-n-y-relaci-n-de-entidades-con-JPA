package aplicaciones.edu.mx.aplicacionesAli.models;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "superadministradores")
@Data
public class Superadministrador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String claveAccesoMaestra;
}
package ni.edu.uam.EjemploOX.modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.annotation.processing.Generated;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString

public class Estdiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carrera")
    private long id;

    @Column(name = "nombre_carrera", length = 120, nullable = false)
    private String nombre;

    private String apellido;

    private LocalDate fechaNacimiento;



}

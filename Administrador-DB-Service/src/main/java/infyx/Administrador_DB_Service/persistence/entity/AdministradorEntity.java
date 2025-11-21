package infyx.Administrador_DB_Service.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Administrador")
@Data
public class AdministradorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigoAdministrador;

    @Column(length = 150, nullable = false)
    private String nombre;

    @Column(length = 150, nullable = false)
    private String apellido;

    @Column(length = 100, unique = true, nullable = false)
    private String correo;

    @Column(nullable = false)
    private String contrasena;

    @Column(length = 8, nullable = false)
    private String telefono;

    @Column(length = 50, nullable = false)
    private String estado;

}

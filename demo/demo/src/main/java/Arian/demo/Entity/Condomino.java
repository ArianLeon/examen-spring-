package Arian.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "condominos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Condomino {
    @Id
    @Column(name = "cedula_condomino", length = 10)
    private String cedulaCondomino;

    @Column(name = "nombre_condomino")
    private String nombreCondomino;

    @Column(name = "apellido_condomino")
    private String apellidoCondomino;

    @Column(name = "celular_condomino")
    private String celularCondomino;

    @Column(name = "telefono_condomino")
    private String telefonoCondomino;

    @ManyToOne
    @JoinColumn(name = "numero_bloque")
    private Bloque bloque;

    @ManyToOne
    @JoinColumn(name = "numero_departamento")
    private Departamento departamento;
}

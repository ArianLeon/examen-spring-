package Arian.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "departamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Departamento {
    @Id
    @Column(name = "numero_departamento", length = 30)
    private String numeroDepartamento;

    @Column(name = "descripcion_departamento")
    private String descripcionDepartamento;

    @ManyToOne
    @JoinColumn(name = "numero_bloque")
    private Bloque bloque;
}

package Arian.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bloques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bloque {
    @Id
    @Column(name = "numero_bloque", length = 20)
    private String numeroBloque;

    @Column(name = "descripcion_bloque")
    private String descripcionBloque;

    @Column(name = "ubicacion")
    private String ubicacion;
}

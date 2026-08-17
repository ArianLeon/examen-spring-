package Arian.demo.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    @Column(name = "anio_mes_pago", length = 7)
    private String anioMesPago;

    @Column(name = "valor_pago_alicuota")
    private Double valorPagoAlicuota;

    @Column(name = "valor_pago_consumo_servicios")
    private Double valorPagoConsumoServicios;

    @ManyToOne
    @JoinColumn(name = "cedula_condomino")
    private Condomino condomino;

    @ManyToOne
    @JoinColumn(name = "numero_bloque")
    private Bloque bloque;

    @ManyToOne
    @JoinColumn(name = "numero_departamento")
    private Departamento departamento;
}

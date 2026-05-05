package co.edu.usco.pw.parqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "registros_parqueadero")
@Data
@Schema(description = "Registro de entrada y salida de un vehículo en el parqueadero")
public class RegistroParqueadero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(description = "Placa del vehículo, máximo 6 caracteres", example = "ABC123")
    @Column(nullable = false, length = 6)
    private String placa;

    @Schema(description = "Hora de entrada del vehículo", example = "8")
    @Column(nullable = false)
    private Integer horaEntrada;

    @Schema(description = "Hora de salida del vehículo", example = "12")
    private Integer horaSalida;

    @Schema(description = "Ubicación asignada dentro del parqueadero", example = "A-2")
    @Column(nullable = false)
    private String ubicacion;

    @ManyToOne
    @JoinColumn(name = "tipo_vehiculo_id", nullable = false)
    private TipoVehiculo tipoVehiculo;
}
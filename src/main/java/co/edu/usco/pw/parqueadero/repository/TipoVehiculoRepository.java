package co.edu.usco.pw.parqueadero.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.usco.pw.parqueadero.model.TipoVehiculo;

public interface TipoVehiculoRepository extends JpaRepository<TipoVehiculo, Long> {
}
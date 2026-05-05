package co.edu.usco.pw.parqueadero.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.usco.pw.parqueadero.model.RegistroParqueadero;

public interface RegistroParqueaderoRepository extends JpaRepository<RegistroParqueadero, Long> {
}
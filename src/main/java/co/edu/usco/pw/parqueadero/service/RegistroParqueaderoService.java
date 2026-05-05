package co.edu.usco.pw.parqueadero.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.edu.usco.pw.parqueadero.model.RegistroParqueadero;
import co.edu.usco.pw.parqueadero.repository.RegistroParqueaderoRepository;

@Service
public class RegistroParqueaderoService {

    private final RegistroParqueaderoRepository registroRepository;

    public RegistroParqueaderoService(RegistroParqueaderoRepository registroRepository) {
        this.registroRepository = registroRepository;
    }

    public List<RegistroParqueadero> listar() {
        return registroRepository.findAll();
    }

    public Optional<RegistroParqueadero> buscarPorId(Long id) {
        return registroRepository.findById(id);
    }

    public RegistroParqueadero guardar(RegistroParqueadero registro) {
        return registroRepository.save(registro);
    }

    public RegistroParqueadero actualizar(Long id, RegistroParqueadero detalles) {
        RegistroParqueadero registro = registroRepository.findById(id).orElseThrow();

        registro.setPlaca(detalles.getPlaca());
        registro.setHoraEntrada(detalles.getHoraEntrada());
        registro.setHoraSalida(detalles.getHoraSalida());
        registro.setUbicacion(detalles.getUbicacion());
        registro.setTipoVehiculo(detalles.getTipoVehiculo());

        return registroRepository.save(registro);
    }

    public RegistroParqueadero actualizarUbicacion(Long id, String ubicacion) {
        RegistroParqueadero registro = registroRepository.findById(id).orElseThrow();
        registro.setUbicacion(ubicacion);
        return registroRepository.save(registro);
    }

    public void eliminar(Long id) {
        registroRepository.deleteById(id);
    }
}
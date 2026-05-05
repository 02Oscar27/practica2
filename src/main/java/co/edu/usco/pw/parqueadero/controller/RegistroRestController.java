package co.edu.usco.pw.parqueadero.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.usco.pw.parqueadero.model.RegistroParqueadero;
import co.edu.usco.pw.parqueadero.service.RegistroParqueaderoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/registros")
@Tag(name = "Registros Parqueadero", description = "Servicios para gestionar entradas y salidas de vehículos")
public class RegistroRestController {

    private final RegistroParqueaderoService registroService;

    public RegistroRestController(RegistroParqueaderoService registroService) {
        this.registroService = registroService;
    }

    @GetMapping
    @Operation(summary = "Listar registros", description = "Permite visualizar todos los vehículos registrados en el parqueadero")
    public List<RegistroParqueadero> listar() {
        return registroService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar registro por ID", description = "Consulta un registro específico del parqueadero")
    public ResponseEntity<RegistroParqueadero> buscarPorId(@PathVariable Long id) {
        return registroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear registro", description = "Permite registrar la entrada de un vehículo")
    public RegistroParqueadero crear(@RequestBody RegistroParqueadero registro) {
        return registroService.guardar(registro);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar registro", description = "Permite modificar la información completa de un registro")
    public ResponseEntity<RegistroParqueadero> actualizar(
            @PathVariable Long id,
            @RequestBody RegistroParqueadero registro) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(registroService.actualizar(id, registro));
    }

    @PatchMapping("/{id}/ubicacion")
    @Operation(summary = "Actualizar ubicación", description = "Permite al acomodador actualizar únicamente la ubicación del vehículo")
    public ResponseEntity<RegistroParqueadero> actualizarUbicacion(
            @PathVariable Long id,
            @RequestParam String ubicacion) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(registroService.actualizarUbicacion(id, ubicacion));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar registro", description = "Permite eliminar un registro del parqueadero")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        registroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
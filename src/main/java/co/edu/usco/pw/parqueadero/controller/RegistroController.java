package co.edu.usco.pw.parqueadero.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import co.edu.usco.pw.parqueadero.model.RegistroParqueadero;
import co.edu.usco.pw.parqueadero.repository.TipoVehiculoRepository;
import co.edu.usco.pw.parqueadero.service.RegistroParqueaderoService;

@Controller
@RequestMapping("/parqueadero")
public class RegistroController {

    private final RegistroParqueaderoService registroService;
    private final TipoVehiculoRepository tipoVehiculoRepository;

    public RegistroController(RegistroParqueaderoService registroService,
                              TipoVehiculoRepository tipoVehiculoRepository) {
        this.registroService = registroService;
        this.tipoVehiculoRepository = tipoVehiculoRepository;
    }

    @GetMapping("/listar")
    public String listar(Model model, Authentication authentication) {

        boolean esAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

        boolean esAcomodador = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ACOMODADOR"));

        model.addAttribute("registros", registroService.listar());
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("esAcomodador", esAcomodador);

        return "listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("registro", new RegistroParqueadero());
        model.addAttribute("tipos", tipoVehiculoRepository.findAll());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute RegistroParqueadero registro) {
        registroService.guardar(registro);
        return "redirect:/parqueadero/listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        RegistroParqueadero registro = registroService.buscarPorId(id).orElseThrow();
        model.addAttribute("registro", registro);
        model.addAttribute("tipos", tipoVehiculoRepository.findAll());
        return "formulario";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute RegistroParqueadero registro) {
        registroService.actualizar(id, registro);
        return "redirect:/parqueadero/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        registroService.eliminar(id);
        return "redirect:/parqueadero/listar";
    }

    @GetMapping("/ubicacion/{id}")
    public String formularioUbicacion(@PathVariable Long id, Model model) {
        RegistroParqueadero registro = registroService.buscarPorId(id).orElseThrow();
        model.addAttribute("registro", registro);
        return "actualizarUbicacion";
    }

    @PostMapping("/ubicacion/{id}")
    public String actualizarUbicacion(@PathVariable Long id, @RequestParam String ubicacion) {
        registroService.actualizarUbicacion(id, ubicacion);
        return "redirect:/parqueadero/listar";
    }
}
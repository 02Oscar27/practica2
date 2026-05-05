package co.edu.usco.pw.parqueadero.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/sinPermiso")
    public String sinPermiso() {
        return "sinPermiso";
    }

    @GetMapping("/inicio")
    public String inicio(Authentication authentication) {

        boolean esAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

        boolean esAcomodador = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ACOMODADOR"));

        if (esAdmin) {
            return "redirect:/admin/inicio";
        } else if (esAcomodador) {
            return "redirect:/acomodador/inicio";
        } else {
            return "redirect:/cliente/inicio";
        }
    }

    @GetMapping("/admin/inicio")
    public String adminInicio() {
        return "adminInicio";
    }

    @GetMapping("/acomodador/inicio")
    public String acomodadorInicio() {
        return "acomodadorInicio";
    }

    @GetMapping("/cliente/inicio")
    public String clienteInicio() {
        return "clienteInicio";
    }
}
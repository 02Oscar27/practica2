package co.edu.usco.pw.parqueadero.controller;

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

    @GetMapping("/admin/inicio")
    public String adminInicio() {
        return "admin-inicio";
    }

    @GetMapping("/acomodador/inicio")
    public String acomodadorInicio() {
        return "acomodador-inicio";
    }

    @GetMapping("/cliente/inicio")
    public String clienteInicio() {
        return "cliente-inicio";
    }
}
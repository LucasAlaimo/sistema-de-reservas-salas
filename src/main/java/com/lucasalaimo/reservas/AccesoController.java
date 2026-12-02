package com.lucasalaimo.reservas;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccesoController {

    @GetMapping({"/", "/index.html", "/login"})
    public String acceso(Principal usuario) {
        if (usuario != null) {
            return "redirect:/inicio";
        }
        return "login";
    }

    @GetMapping("/inicio")
    public String inicio() {
        return "inicio";
    }
}
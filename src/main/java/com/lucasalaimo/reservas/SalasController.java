package com.lucasalaimo.reservas;

import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SalasController {

    private final JdbcTemplate jdbc;

    public SalasController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/salas")
    public String listarSalas(Model model) {
        String sql = "SELECT nombre FROM public.salas ORDER BY id";
        var nombres = jdbc.queryForList(sql, String.class);

        model.addAttribute("salas", nombres);
        return "salas";
    }
}
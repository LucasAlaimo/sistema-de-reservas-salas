package com.lucasalaimo.reservas;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistroController {

    private final JdbcTemplate jdbc;
    private final PasswordEncoder passwordEncoder;

    public RegistroController(JdbcTemplate jdbc, PasswordEncoder passwordEncoder) {
        this.jdbc = jdbc;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/registro")
    public String mostrarFormulario() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@RequestParam String nombre,
                            @RequestParam String email,
                            @RequestParam String password,
                            Model model,
                            RedirectAttributes mensajes) {

        nombre = nombre.strip();
        email = email.strip().toLowerCase(Locale.ROOT);

        // Conservamos estos campos si el usuario tiene que corregir el formulario.
        model.addAttribute("nombre", nombre);
        model.addAttribute("email", email);

        if (nombre.isBlank() || nombre.length() > 100) {
            model.addAttribute("error", "Ingresá un nombre de hasta 100 caracteres.");
            return "registro";
        }

        if (email.length() > 254 || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            model.addAttribute("error", "Revisá la dirección de correo.");
            return "registro";
        }

       if (password.isBlank() || password.length() < 12 || password.getBytes(StandardCharsets.UTF_8).length > 72) {
                model.addAttribute("error", "Usá al menos 12 caracteres y un máximo de 72 bytes. " + "La contraseña no puede contener solo espacios.");
                return "registro";
            }

        String sql = """
                INSERT INTO public.usuarios (nombre, email, password_hash)
                VALUES (?, ?, ?)
                ON CONFLICT DO NOTHING
                """;

        int filasCreadas = jdbc.update(sql, nombre, email, passwordEncoder.encode(password));

        if (filasCreadas == 0) {
            model.addAttribute("error", "Ya existe una cuenta con ese correo.");
            return "registro";
        }

        mensajes.addFlashAttribute("exito", "Tu cuenta de cliente se creó correctamente.");
        return "redirect:/registro";
    }
}
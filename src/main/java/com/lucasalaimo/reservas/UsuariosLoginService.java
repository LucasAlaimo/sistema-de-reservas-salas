package com.lucasalaimo.reservas;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuariosLoginService implements UserDetailsService {

    private final JdbcTemplate jdbc;

    public UsuariosLoginService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        String sql = """
                SELECT email, password_hash, rol
                FROM public.usuarios
                WHERE lower(btrim(email)) = lower(btrim(?))
                """;

        var usuarios = jdbc.query(sql, (fila, numeroFila) ->
                User.withUsername(fila.getString("email"))
                        .password(fila.getString("password_hash"))
                        .roles(fila.getString("rol"))
                        .build(),
                email
        );

        if (usuarios.isEmpty()) {
            throw new UsernameNotFoundException("Cuenta no encontrada");
        }

        return usuarios.getFirst();
    }
}
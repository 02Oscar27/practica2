package co.edu.usco.pw.parqueadero.service;

import java.util.List;
import java.util.Map;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    public CustomUserDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        try {
            String sqlUsuario = "SELECT username, password, enabled FROM usuarios WHERE username = ?";
            Map<String, Object> usuario = jdbcTemplate.queryForMap(sqlUsuario, username);

            String sqlRoles = """
                    SELECT r.nombre
                    FROM roles r
                    INNER JOIN usuarios_roles ur ON r.id = ur.rol_id
                    INNER JOIN usuarios u ON u.id = ur.usuario_id
                    WHERE u.username = ?
                    """;

            List<String> roles = jdbcTemplate.queryForList(sqlRoles, String.class, username);

            return User.withUsername(usuario.get("username").toString())
                    .password(usuario.get("password").toString())
                    .authorities(roles.toArray(new String[0]))
                    .disabled(((Number) usuario.get("enabled")).intValue() == 0)
                    .build();

        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
    }
}
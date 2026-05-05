package co.edu.usco.pw.parqueadero.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth

                .requestMatchers("/login", "/sinPermiso").permitAll()
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                
                .requestMatchers("/inicio").authenticated()

                .requestMatchers("/admin/**").hasAuthority("ADMINISTRADOR")
                .requestMatchers("/acomodador/**").hasAnyAuthority("ACOMODADOR", "ADMINISTRADOR")
                .requestMatchers("/cliente/**").hasAnyAuthority("CLIENTE", "ACOMODADOR", "ADMINISTRADOR")
                
                .requestMatchers("/parqueadero/listar")
                .hasAnyAuthority("ADMINISTRADOR", "ACOMODADOR", "CLIENTE")

                .requestMatchers("/parqueadero/nuevo", "/parqueadero/guardar")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/parqueadero/editar/**", "/parqueadero/actualizar/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/parqueadero/eliminar/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/parqueadero/ubicacion/**")
                .hasAnyAuthority("ADMINISTRADOR", "ACOMODADOR")

                .requestMatchers(HttpMethod.GET, "/api/registros/**")
                .hasAnyAuthority("CLIENTE", "ACOMODADOR", "ADMINISTRADOR")

                .requestMatchers(HttpMethod.POST, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers(HttpMethod.PUT, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers(HttpMethod.PATCH, "/api/registros/*/ubicacion")
                .hasAnyAuthority("ACOMODADOR", "ADMINISTRADOR")

                .requestMatchers(HttpMethod.DELETE, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")
                
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .successHandler((request, response, authentication) -> {

                    boolean esAdmin = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

                    boolean esAcomodador = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ACOMODADOR"));

                    if (esAdmin) {
                        response.sendRedirect("/admin/inicio");
                    } else if (esAcomodador) {
                        response.sendRedirect("/acomodador/inicio");
                    } else {
                        response.sendRedirect("/cliente/inicio");
                    }
                })
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );

        http.exceptionHandling(exception -> exception
                .accessDeniedPage("/sinPermiso")
        );

        return http.build();
    }
}
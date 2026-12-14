package es.safareyes.swapclosetsmpd.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JWTService jwtService;
    private final UsuarioDetallesService usuarioDetallesService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain cadenaSeguridad(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(e -> e.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/error").permitAll()
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/prendas/**", "/api/v1/categorias/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/categorias/**", "/api/v1/estilos/**").hasRole("ADMIN")
                        .requestMatchers("/api/v1/informes/**").hasAnyRole("ADMIN", "MODERADOR")
                        .requestMatchers(HttpMethod.POST, "/api/v1/prendas/**").hasRole("USUARIO")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/prendas/**").hasRole("USUARIO")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/prendas/**").hasAnyRole("USUARIO", "MODERADOR")
                        .requestMatchers(HttpMethod.GET, "/api/v1/usuarios/afines").hasRole("USUARIO")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/usuarios/**").hasRole("USUARIO")
                        .requestMatchers("/api/v1/solicitudes/**").hasRole("USUARIO")
                        .anyRequest().authenticated())
                .addFilterBefore(new JWTFilter(jwtService, usuarioDetallesService),
                        UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}

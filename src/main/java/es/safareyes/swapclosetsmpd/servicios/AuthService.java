package es.safareyes.swapclosetsmpd.servicios;

import es.safareyes.swapclosetsmpd.Repositorios.IRepositorioPerfil;
import es.safareyes.swapclosetsmpd.Repositorios.IRepositorioUsuario;
import es.safareyes.swapclosetsmpd.dtos.LoginDTO;
import es.safareyes.swapclosetsmpd.dtos.LoginResponse;
import es.safareyes.swapclosetsmpd.dtos.RegistroDTO;
import es.safareyes.swapclosetsmpd.excepciones.ElementoDuplicado;
import es.safareyes.swapclosetsmpd.modelos.Perfil;
import es.safareyes.swapclosetsmpd.modelos.Rol;
import es.safareyes.swapclosetsmpd.modelos.Usuario;
import es.safareyes.swapclosetsmpd.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final IRepositorioUsuario usuarioRepository;
    private final IRepositorioPerfil perfilRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    @Transactional
    public LoginResponse registrar(RegistroDTO dto) {
        if (usuarioRepository.existsByEmailIgnoreCase(dto.email())) {
            throw new ElementoDuplicado("Ya existe un usuario con el email " + dto.email());
        }
        if (usuarioRepository.existsByUsernameIgnoreCase(dto.username())) {
            throw new ElementoDuplicado("Ya existe un usuario con el nombre " + dto.username());
        }

        Usuario usuario = Usuario.builder()
                .username(dto.username())
                .email(dto.email())
                .contrasena(passwordEncoder.encode(dto.password()))
                .rol(Rol.USUARIO)
                .build();
        usuarioRepository.save(usuario);

        Perfil perfil = Perfil.builder()
                .nombre(dto.nombre())
                .apellido1(dto.apellido1())
                .email(dto.email())
                .fechaNacimiento(dto.fechaNacimiento())
                .usuario(usuario)
                .build();
        perfilRepository.save(perfil);

        return new LoginResponse(jwtService.generar(usuario));
    }

    public LoginResponse login(LoginDTO dto) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(dto.email())
                .orElseThrow(() -> new BadCredentialsException("Email o contraseña incorrectos"));

        if (!passwordEncoder.matches(dto.password(), usuario.getPassword())) {
            throw new BadCredentialsException("Email o contraseña incorrectos");
        }

        return new LoginResponse(jwtService.generar(usuario));
    }
}

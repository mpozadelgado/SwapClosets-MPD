package es.safareyes.swapclosetsmpd.Controladores;

import es.safareyes.swapclosetsmpd.dtos.LoginDTO;
import es.safareyes.swapclosetsmpd.dtos.LoginResponse;
import es.safareyes.swapclosetsmpd.dtos.RegistroDTO;
import es.safareyes.swapclosetsmpd.servicios.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponse registro(@Valid @RequestBody RegistroDTO dto) {
        return authService.registrar(dto);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginDTO dto) {
        return authService.login(dto);
    }
}

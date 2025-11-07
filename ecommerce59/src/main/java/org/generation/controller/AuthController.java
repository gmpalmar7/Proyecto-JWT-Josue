package org.generation.controller;


import lombok.AllArgsConstructor;
import org.generation.dto.AuthRequest;
import org.generation.dto.AuthResponse;
import org.generation.model.Users;
import org.generation.service.JwtService;
import org.generation.service.UsersServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api/auth")
@AllArgsConstructor //@autowired
public class AuthController {
    //inyectar el servicio
    private final AuthenticationManager authenticationManager;
    private final UsersServiceImpl usersServiceImpl;
    private final JwtService jwtService;

    @PostMapping(path = "/register")//http://localhost:8080/api/auth/register
    public Users registerUser(@RequestBody Users user){
        return usersServiceImpl.addUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        try {
            // 1. Autenticar usando el email y password
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password()
                    )
            );

            // 2. Si es exitoso, cargar UserDetails
            final UserDetails userDetails = usersServiceImpl.loadUserByUsername(request.email());

            // 3. Generar el token JWT
            final String jwt = jwtService.generateToken(userDetails);

            // 4. Devolver el token
            return ResponseEntity.ok(new AuthResponse(jwt));

        } catch (BadCredentialsException e) {
            // Si las credenciales son incorrectas
            return ResponseEntity.status(401).body(new AuthResponse("Email o contraseña incorrectos"));
        }
    }

}
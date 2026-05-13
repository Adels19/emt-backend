package mk.ukim.finki.wp.emtlab1.web;

import mk.ukim.finki.wp.emtlab1.model.domain.User;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.Role;
import mk.ukim.finki.wp.emtlab1.repository.UserRepository;
import mk.ukim.finki.wp.emtlab1.security.JwtTokenUtil;
import mk.ukim.finki.wp.emtlab1.web.dto.AuthResponse;
import mk.ukim.finki.wp.emtlab1.web.dto.LoginRequest;
import mk.ukim.finki.wp.emtlab1.web.dto.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenUtil jwtTokenUtil,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenUtil = jwtTokenUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        String token = jwtTokenUtil.generateToken(auth.getName());

        User user = userRepository.findByUsername(auth.getName()).orElseThrow();

        return ResponseEntity.ok(
                new AuthResponse(token, user.getRole().name())
        );
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        if (userRepository.findByUsername(request.username()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        User user = new User(
                request.username(),
                passwordEncoder.encode(request.password()),
                Role.ROLE_USER
        );

        userRepository.save(user);

        String token = jwtTokenUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(
                new AuthResponse(token, user.getRole().name())
        );
    }
}
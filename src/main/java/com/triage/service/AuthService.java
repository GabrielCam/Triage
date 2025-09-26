package com.triage.service;

import com.triage.dto.RegisterRequest;
import com.triage.model.Rol;
import com.triage.model.Usuario;
import com.triage.repository.RolRepository;
import com.triage.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class AuthService implements UserDetailsService {

    private final UsuarioRepository userRepository;
    private final RolRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, RolRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = usuarioRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        Usuario user = new Usuario();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());

        // Si el DTO trae roles → buscarlos y asignarlos
        if (request.getRoles() != null && !request.getRoles().isEmpty()) {
            request.getRoles().forEach(rolName -> {
                Rol role = roleRepository.findByNombre(rolName)
                        .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + rolName));
                user.getRoles().add(role);
            });
        } else {
            // Rol por defecto
            Rol roleUser = roleRepository.findByNombre("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
            user.getRoles().add(roleUser);
        }

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = userRepository.findByUsername(email)
                .orElseGet(() -> userRepository.findByEmail(email)
                        .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado")));

        return new User(usuario.getEmail(), usuario.getPassword(),
                usuario.getRoles().stream()
                        .map(r -> new SimpleGrantedAuthority(r.getNombre()))
                        .collect(Collectors.toList()));
    }

}
package com.homehub.identity.auth;

import com.homehub.common.exception.BusinessException;
import com.homehub.common.exception.ResourceNotFoundException;
import com.homehub.identity.role.Role;
import com.homehub.identity.role.RoleRepository;
import com.homehub.identity.user.User;
import com.homehub.identity.user.UserRepository;
import com.homehub.identity.user.UserRole;
import com.homehub.identity.user.UserRoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       UserRoleRepository userRoleRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        userRepository.findByEmail(request.email()).ifPresent(user -> {
            throw new BusinessException("User already exists for email " + request.email(), "USER_ALREADY_EXISTS");
        });

        Role role = roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role created = new Role();
            created.setName("ROLE_USER");
            return roleRepository.save(created);
        });

        User user = new User();
        user.setEmail(request.email());
        user.setFullName(request.fullName());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user = userRepository.save(user);

        UserRole userRole = new UserRole();
        userRole.setUser(user);
        userRole.setRole(role);
        userRoleRepository.save(userRole);

        Set<String> roles = Set.of(role.getName());
        return new AuthResponse(user.getId(), user.getEmail(), user.getFullName(), roles, jwtService.generateToken(user.getEmail(), roles));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.email()));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BusinessException("Invalid credentials", "INVALID_CREDENTIALS");
        }

        Set<String> roles = userRoleRepository.findByUser_Id(user.getId()).stream()
                .map(userRole -> userRole.getRole().getName())
                .collect(Collectors.toSet());

        return new AuthResponse(user.getId(), user.getEmail(), user.getFullName(), roles, jwtService.generateToken(user.getEmail(), roles));
    }

    @Transactional(readOnly = true)
    public CurrentUserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", email));

        Set<String> roles = userRoleRepository.findByUser_Id(user.getId()).stream()
                .map(userRole -> userRole.getRole().getName())
                .collect(Collectors.toSet());

        return new CurrentUserResponse(user.getId(), user.getEmail(), user.getFullName(), roles);
    }
}

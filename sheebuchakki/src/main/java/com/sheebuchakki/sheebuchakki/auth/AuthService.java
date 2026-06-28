package com.sheebuchakki.sheebuchakki.auth;

import com.sheebuchakki.sheebuchakki.dto.LoginRequest;
import com.sheebuchakki.sheebuchakki.dto.LoginResponse;
import com.sheebuchakki.sheebuchakki.entity.User;
import com.sheebuchakki.sheebuchakki.enums.Role;
import com.sheebuchakki.sheebuchakki.repository.UserRepository;
import com.sheebuchakki.sheebuchakki.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getPhoneNumber(),
                        request.getPassword()
                )
        );

        String token = jwtUtil.generateToken(request.getPhoneNumber());

        return new LoginResponse(token);
    }

    public void registerOwner() {

        if (userRepository.findByPhoneNumber("9876543210").isPresent()) {
            return;
        }

        User owner = new User();

        owner.setName("Pushpey");
        owner.setPhoneNumber("9876543210");
        owner.setPassword(passwordEncoder.encode("admin123"));
        owner.setRole(Role.OWNER);

        userRepository.save(owner);
    }
}
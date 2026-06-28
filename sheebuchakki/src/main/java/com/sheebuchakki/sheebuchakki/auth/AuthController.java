package com.sheebuchakki.sheebuchakki.auth;

import com.sheebuchakki.sheebuchakki.dto.LoginRequest;
import com.sheebuchakki.sheebuchakki.dto.LoginResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }

    @PostMapping("/register-owner")
    public String registerOwner() {
        authService.registerOwner();
        return "Owner created successfully";
    }
}
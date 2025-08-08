package com.mibancavirtual.presentation.controller.auth;

import com.mibancavirtual.presentation.dto.request.auth.LoginRequestDTO;
import com.mibancavirtual.presentation.dto.request.auth.RegisterRequestDTO;
import com.mibancavirtual.service.implementation.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mibanca/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequestDTO request) {
        log.info("Register request: {}", request);
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> authentication(@Valid @RequestBody LoginRequestDTO request) {
        log.info("Login request: {}", request);
        return ResponseEntity.ok(authService.authentication(request));
    }
}

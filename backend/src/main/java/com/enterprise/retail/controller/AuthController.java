package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.LoginRequest;
import com.enterprise.retail.dto.response.AuthResponse;
import com.enterprise.retail.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/auth") @RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;
  @PostMapping("/login") public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){return ResponseEntity.ok(authService.login(request));}
  @PostMapping("/register") public ResponseEntity<AuthResponse> register(@Valid @RequestBody LoginRequest request){return ResponseEntity.status(201).body(authService.register(request));}
}

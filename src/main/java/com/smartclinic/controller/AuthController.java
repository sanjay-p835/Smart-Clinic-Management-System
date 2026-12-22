package com.smartclinic.controller;
import com.smartclinic.dto.*;import com.smartclinic.service.AuthService;import jakarta.validation.Valid;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController {private final AuthService auth;public AuthController(AuthService a){auth=a;}@PostMapping("/login") public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequest r){return ResponseEntity.ok(ApiResponse.ok("Login successful",auth.login(r)));}}

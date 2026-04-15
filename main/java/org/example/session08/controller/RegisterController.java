package org.example.session08.controller;

import jakarta.validation.Valid;
import org.example.session08.dto.RegisterRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterController {

    @PostMapping("/api/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDto dto) {
        return ResponseEntity.ok("Đăng ký thành công!");
    }
}
package com.app.help_desk.controller;

import com.app.help_desk.dto.UserRequestDTO;
import com.app.help_desk.dto.UserResponseDTO;
import com.app.help_desk.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> criarUsuario(
            @RequestBody UserRequestDTO dto
    ) {
        UserResponseDTO response = userService.criarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

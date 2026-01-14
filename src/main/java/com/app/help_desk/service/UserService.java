package com.app.help_desk.service;

import com.app.help_desk.dto.UserRequestDTO;
import com.app.help_desk.dto.UserResponseDTO;
import com.app.help_desk.entity.Role;
import com.app.help_desk.entity.User;
import com.app.help_desk.exception.BusinessException;
import com.app.help_desk.exception.ResourceNotFoundException;
import com.app.help_desk.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO criarUsuario(UserRequestDTO dto) {

        if (userRepository.existsByEmail(dto.email())) {
            throw new BusinessException("Email já cadastrado");
        }

        User user = User.builder()
                .nome(dto.nome())
                .email(dto.email())
                .senha(dto.senha())
                .role(Role.USER)
                .build();

        User userSalvo = userRepository.save(user);

        return new UserResponseDTO(
                userSalvo.getId(),
                userSalvo.getNome(),
                userSalvo.getEmail(),
                userSalvo.getRole(),
                userSalvo.getCriadoEm()
        );
    }

    public User buscarPorId(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
    }
}

package com.app.helpdesk.service;

import com.app.helpdesk.dto.UserRequestDTO;
import com.app.helpdesk.dto.UserResponseDTO;
import com.app.helpdesk.entity.User;
import com.app.helpdesk.exception.BusinessException;
import com.app.helpdesk.exception.ResourceNotFoundException;
import com.app.helpdesk.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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

        String encryptedPassword = new BCryptPasswordEncoder().encode(dto.senha());

        User user = User.builder()
                .nome(dto.nome())
                .email(dto.email())
                .senha(encryptedPassword)
                .role(dto.role())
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

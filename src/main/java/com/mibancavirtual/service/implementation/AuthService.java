package com.mibancavirtual.service.implementation;

import com.mibancavirtual.persistence.entity.Customer;
import com.mibancavirtual.persistence.entity.User;
import com.mibancavirtual.persistence.repository.CustomerRepository;
import com.mibancavirtual.persistence.repository.UserRepository;
import com.mibancavirtual.presentation.dto.request.auth.LoginRequestDTO;
import com.mibancavirtual.presentation.dto.request.auth.RegisterRequestDTO;
import com.mibancavirtual.presentation.dto.response.auth.AuthResponseDTO;
import com.mibancavirtual.service.interfaces.IAuthService;
import com.mibancavirtual.utils.enums.UserStatusEnum;
import com.mibancavirtual.utils.helpers.UserMapper;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService implements IAuthService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if(customerRepository.existsByDocument(request.getDocument())) {
            throw  new RuntimeException("Customer already exists");
        }

        User user = User.builder()
                .username(request.getDocument())
                .password(bCryptPasswordEncoder.encode(request.getPassword()))
                .status(UserStatusEnum.ENABLED)
                .customer(
                        Customer.builder()
                                .firstName(request.getFirstName())
                                .lastName(request.getLastName())
                                .documentType(request.getDocumentType())
                                .document(request.getDocument())
                                .email(request.getEmail())
                                .phone(request.getPhone())
                                .address(request.getAddress())
                                .build()
                )
                .build();

        return userMapper.mapUserToDto(userRepository.save(user));
    }

    @Override
    public AuthResponseDTO authentication(LoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!UserStatusEnum.ENABLED.equals(user.getStatus()))
            throw new RuntimeException("User is blocked!");

        // Verificar la contraseña
        if (!bCryptPasswordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials!");
        }

        return userMapper.mapUserToDto(user);
    }
}

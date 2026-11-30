package com.scaler.productcatalogserviceevening.services;

import com.scaler.productcatalogserviceevening.dtos.AuthDto;
import com.scaler.productcatalogserviceevening.dtos.UserDto;
import com.scaler.productcatalogserviceevening.models.Role;
import com.scaler.productcatalogserviceevening.models.User;
import com.scaler.productcatalogserviceevening.repository.UserRepository;
import com.scaler.productcatalogserviceevening.utils.PasswordEncoder;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    public User signUp(AuthDto authDto) {
        if(userRepository.existsByEmail(authDto.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(authDto.getEmail());
        user.setPassword(passwordEncoder.passwordEncode().encode(authDto.getPassword()));
        user.setRole(Role.USER);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        return userRepository.save(user);
    }

    public String login(AuthDto authDto) {
        User user = userRepository.findByEmail(authDto.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
        if(!passwordEncoder.passwordEncode().matches(authDto.getPassword(), user.getPassword())){
            throw new RuntimeException("Wrong password");
        }
        return jwtService.generateToken(user);
    }
}

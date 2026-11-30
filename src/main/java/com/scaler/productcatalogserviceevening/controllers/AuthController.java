package com.scaler.productcatalogserviceevening.controllers;

import com.scaler.productcatalogserviceevening.dtos.AuthDto;
import com.scaler.productcatalogserviceevening.dtos.UserDto;
import com.scaler.productcatalogserviceevening.models.User;
import com.scaler.productcatalogserviceevening.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody AuthDto authDto){
        try{
            User user = authService.signUp(authDto);
            UserDto userDto = new UserDto();
            userDto.setEmail(user.getEmail());
            userDto.setRole(user.getRole());
            return new ResponseEntity<>(userDto, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthDto authDto){
        try{
           String token = authService.login(authDto);
           return new ResponseEntity<>(token, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}

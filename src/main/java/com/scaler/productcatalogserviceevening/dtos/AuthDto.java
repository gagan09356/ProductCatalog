package com.scaler.productcatalogserviceevening.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthDto {
    private String email;
    private String password;
    private String role;
}

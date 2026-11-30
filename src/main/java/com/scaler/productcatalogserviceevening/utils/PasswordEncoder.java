package com.scaler.productcatalogserviceevening.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoder {

    public org.springframework.security.crypto.password.PasswordEncoder passwordEncode(){
        return new BCryptPasswordEncoder();
    }
}

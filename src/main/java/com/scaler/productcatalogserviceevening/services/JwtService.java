package com.scaler.productcatalogserviceevening.services;

import com.scaler.productcatalogserviceevening.models.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private SecretKey secretKey;
    private Long expiration;

    public JwtService(@Value("${jwt.secret.key}") String secretString, @Value("${jwt.expirationTime}") Long expiration) {
        this.secretKey = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    public String generateToken(User user) {
        Date now = new Date();
        return Jwts.builder()
                .subject(user.getEmail())
                .issuer("UserTokenService")
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expiration * 1000))
                .signWith(secretKey)
                .claim("role", user.getRole().name())
                .compact();
    }

    public Claims validateAndParse(String token) {
       return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getBody();
    }
}

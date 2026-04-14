package com.homehub.identity.auth;

import com.homehub.common.security.JwtClaimNames;
import com.homehub.common.security.JwtSupportProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Set;

@Service
public class JwtService {

    private final JwtSupportProperties properties;

    public JwtService(JwtSupportProperties properties) {
        this.properties = properties;
    }

    public String generateToken(String subject, Set<String> roles) {
        Instant now = Instant.now();
        SecretKey key = Keys.hmacShaKeyFor(properties.getSecret().getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .subject(subject)
                .issuer(properties.getIssuer())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(properties.getExpirationMinutes(), ChronoUnit.MINUTES)))
                .claim(JwtClaimNames.ROLES, roles)
                .signWith(key)
                .compact();
    }

    public boolean isTokenValid(String token) {
        SecretKey key = Keys.hmacShaKeyFor(properties.getSecret().getBytes(StandardCharsets.UTF_8));
        Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
        return true;
    }
}
